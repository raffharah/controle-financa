package br.com.financa.controle_financas.controller;

import br.com.financa.controle_financas.model.Transacao;
import br.com.financa.controle_financas.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {
    @Autowired
    TransacaoRepository transacaoRepository;
    @PostMapping("/save")
    public String saveTransacao(@RequestBody Transacao transacao) {
        transacaoRepository.save(transacao);
        return "Transacao salva com sucesso!";
    }

    @GetMapping("/list")
    public List<Transacao> listTransacoes() {
        return transacaoRepository.findAll();
    }
}

