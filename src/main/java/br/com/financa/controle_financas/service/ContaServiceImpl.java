package br.com.financa.controle_financas.service;

import br.com.financa.controle_financas.model.Conta;
import br.com.financa.controle_financas.repository.ContaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ContaServiceImpl implements ContaService {

    private final ContaRepository contaRepository;

    public ContaServiceImpl(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    @Override
    public Conta findById(Long id) {
        return contaRepository.findById(id).orElseThrow(() -> new RuntimeException("Conta nao encontrada"));
    }

    @Override
    public void atualizaSaldo(long contaId, BigDecimal valorTransacao, String tipo) {
        Conta conta = findById(contaId);
        BigDecimal novoSaldo;

        if (tipo.equals("ENTRADA")) {
            novoSaldo = conta.getSaldo().add(valorTransacao);
        } else if (tipo.equals("SAIDA")){
            novoSaldo = conta.getSaldo().subtract(valorTransacao);
        } else {
            throw new RuntimeException("Tipo de transacao invalido");
        }
        conta.setSaldo(novoSaldo);
        contaRepository.save(conta);
    }
}
