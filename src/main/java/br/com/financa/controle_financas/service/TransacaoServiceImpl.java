package br.com.financa.controle_financas.service;

import br.com.financa.controle_financas.model.Transacao;
import br.com.financa.controle_financas.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransacaoServiceImpl implements TransacaoService {

    private final TransacaoRepository transacaoRepository;
    private final ContaService contaService;

    public TransacaoServiceImpl(TransacaoRepository transacaoRepository, ContaService contaService) {
        this.transacaoRepository = transacaoRepository;
        this.contaService = contaService;
    }

    @Override
    public Transacao save(Transacao transacao) {
        if (transacao.getValor().doubleValue() <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }
        Transacao salva = transacaoRepository.save(transacao);
        contaService.atualizaSaldo(
                salva.getConta().getId(),
                salva.getValor(),
                salva.getTipo()
        );
        return salva;
    }

    @Override
    public Transacao delete(Transacao transacao) {
        String tipoReverte;
        if (transacao.getTipo().equalsIgnoreCase("SAIDA")) {
            tipoReverte = "ENTRADA";
        } else {
            tipoReverte = "SAIDA";
        }
        contaService.atualizaSaldo(
                transacao.getConta().getId(),
                transacao.getValor(),
                tipoReverte
        );
        transacaoRepository.delete(transacao);
        return transacao;
    }

    @Override
    public List<Transacao> findAll() {
        return transacaoRepository.findAll();
    }
}
