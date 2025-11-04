package br.com.financa.controle_financas.controller;

import br.com.financa.controle_financas.model.Transacao;
import br.com.financa.controle_financas.service.TransacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {
    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping("/save")
    public String saveTransacao(@RequestBody Transacao transacao) {
        transacaoService.save(transacao);
        return "Transacao salva com sucesso!";
    }

    @GetMapping("/list")
    public List<Transacao> listTransacoes() {
        return transacaoService.findAll();
    }

    @PutMapping("delete")
    public String deleteTransacao(@RequestBody Transacao transacao) {
        transacaoService.delete(transacao);
        return "Transacao deletada com sucesso!";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}

