package br.com.doemais.repository;

import br.com.doemais.entity.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {
    long countByCampanhaId(Long campanhaId);
}