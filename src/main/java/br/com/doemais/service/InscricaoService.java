
package br.com.doemais.service;

import br.com.doemais.entity.Campanha;
import br.com.doemais.entity.Inscricao;
import br.com.doemais.repository.CampanhaRepository;
import br.com.doemais.repository.InscricaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class InscricaoService {

    private final InscricaoRepository repository;
    private final CampanhaRepository campanhaRepository;

    public InscricaoService(
            InscricaoRepository repository,
            CampanhaRepository campanhaRepository) {
        this.repository = repository;
        this.campanhaRepository = campanhaRepository;
    }

    public List<Inscricao> listarTodas() {
        return repository.findAll();
    }

    public Inscricao buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Inscrição não encontrada"
                ));
    }


    public Inscricao salvar(Inscricao inscricao) {

        if (inscricao.getCampanha() == null ||
                inscricao.getCampanha().getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Informe a campanha da inscrição"
            );
        }

        Long campanhaId = inscricao.getCampanha().getId();

        Campanha campanha = campanhaRepository.findById(campanhaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Campanha não encontrada"
                ));

        long inscricoesRealizadas = repository.countByCampanhaId(campanhaId);

        if (campanha.getVagas() == null ||
                inscricoesRealizadas >= campanha.getVagas()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Não há mais vagas disponíveis nesta campanha"
            );
        }

        inscricao.setCampanha(campanha);

        return repository.save(inscricao);
    }


    public void excluir(Long id) {
        Inscricao inscricao = buscarPorId(id);
        repository.delete(inscricao);
    }
}