package br.com.financa.controle_financas.repository;

import br.com.financa.controle_financas.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}
