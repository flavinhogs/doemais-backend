
package br.com.doemais.service;

import br.com.doemais.entity.Campanha;
import br.com.doemais.repository.CampanhaRepository;
import br.com.doemais.repository.InscricaoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampanhaService {

    private final CampanhaRepository repository;
    private final InscricaoRepository inscricaoRepository;

    public CampanhaService(
            CampanhaRepository repository,
            InscricaoRepository inscricaoRepository) {
        this.repository = repository;
        this.inscricaoRepository = inscricaoRepository;
    }

    public List<Campanha> listarTodas() {
        return repository.findAll();
    }

    public Campanha buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Campanha não encontrada"
                ));
    }

    public Campanha salvar(Campanha campanha) {
        return repository.save(campanha);
    }

    public Campanha atualizar(Long id, Campanha campanha) {
        Campanha existente = buscarPorId(id);
        long inscricoes = inscricaoRepository.countByCampanhaId(id);

        if (campanha.getVagas() < inscricoes) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A quantidade de vagas não pode ser menor que o número de inscrições realizadas."
            );
        }

        existente.setNome(campanha.getNome());
        existente.setDescricao(campanha.getDescricao());
        existente.setLocal(campanha.getLocal());
        existente.setData(campanha.getData());
        existente.setHorario(campanha.getHorario());
        existente.setVagas(campanha.getVagas());

        return repository.save(existente);
    }

    public void excluir(Long id) {

        Campanha campanha = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Campanha não encontrada"
                ));

        long inscricoes = inscricaoRepository.countByCampanhaId(id);

        if (inscricoes > 0) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Não é possível excluir uma campanha que possui inscrições."
            );
        }

        repository.delete(campanha);
    }
}
