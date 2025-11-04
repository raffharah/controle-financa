package br.com.financa.controle_financas.service;

import br.com.financa.controle_financas.model.Conta;

import java.math.BigDecimal;

public interface ContaService {
    Conta findById(Long id);
    void atualizaSaldo(long contaId, BigDecimal valorTransacao, String tipo);
}
