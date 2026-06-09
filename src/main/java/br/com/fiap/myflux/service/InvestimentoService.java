package br.com.fiap.myflux.service;

import br.com.fiap.myflux.model.Investimento;
import br.com.fiap.myflux.repository.InvestimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InvestimentoService {

    @Autowired
    private InvestimentoRepository investimentoRepository;

    public Investimento save(Investimento investimento){
        return investimentoRepository.save(investimento);
    }
    public Investimento findById(Long idInvestimento){
        Optional<Investimento> investimento = investimentoRepository.findById(idInvestimento);
        if (investimento.isPresent()){
            return investimento.get();
        } else {
            throw new RuntimeException("Investimento não encontrado");
        }
    }
    public List<Investimento> getAll(){
        return investimentoRepository.findAll();
    }
    public List<Investimento> findByUsuario(Long idUsuario){
        return investimentoRepository.findByConta_Usuario_IdUsuario(idUsuario);
    }
    public List<Investimento> findByConta(Long idConta) {
        return investimentoRepository.findByConta_IdConta(idConta);
    }
    public void delete(Long idInvestimento) {
        Optional<Investimento> investimento = investimentoRepository.findById(idInvestimento);
        if (investimento.isPresent()){
            investimentoRepository.deleteById(idInvestimento);
        } else {
            throw new RuntimeException("Investimento não encontrado");
        }
    }
    public Investimento update(Long idInvestimento, Investimento investimento) {
        Optional<Investimento> investimentoAtual = investimentoRepository.findById(idInvestimento);
        if (investimentoAtual.isPresent()) {
            investimento.setIdInvestimento(idInvestimento);
            investimento.setDataCadastroInvestimento(investimentoAtual.get().getDataCadastroInvestimento());
            return investimentoRepository.save(investimento);
        } else {
            throw new RuntimeException("Investimento não encontrado");
        }
    }
}
