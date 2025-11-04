package br.com.financa.controle_financas.service;

import br.com.financa.controle_financas.model.Transacao;

import java.util.List;

public interface TransacaoService {

    Transacao save(Transacao transacao);

    List<Transacao> findAll();

    Transacao delete(Transacao transacao);
}


