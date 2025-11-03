package br.com.financa.controle_financas.repository;

import br.com.financa.controle_financas.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

}
