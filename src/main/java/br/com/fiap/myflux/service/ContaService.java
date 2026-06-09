package br.com.fiap.myflux.service;

import br.com.fiap.myflux.model.Conta;
import br.com.fiap.myflux.model.Usuario;
import br.com.fiap.myflux.repository.ContaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContaService {

    @Autowired
    private ContaRepository contaRepository;

    public Conta save(Conta conta){
        return contaRepository.save(conta);
    }
    public Conta findById(Long idConta){
        Optional<Conta> conta = contaRepository.findById(idConta);
        if (conta.isPresent()){
            return conta.get();
        } else {
            throw new RuntimeException("Conta não encontrada");
        }
    }
    public List<Conta> getAll(){
        return contaRepository.findAll();
    }
    public List<Conta> findByUsuario( Long idUsusario) {
        return contaRepository.findByUsuario_IdUsuario(idUsusario);
    }
    public void delete(Long idConta){
        Optional<Conta> conta = contaRepository.findById(idConta);
        if (conta.isPresent()) {
            contaRepository.deleteById(idConta);
        } else {
            throw new RuntimeException("Conta não encontrada");
        }
    }
    public Conta update(Long idConta, Conta conta){
        Optional<Conta> contaAtual = contaRepository.findById(idConta);
        if (contaAtual.isPresent()) {
            conta.setIdConta(idConta);
            return contaRepository.save(conta);
        } else {
            throw new RuntimeException("Conta não encontrada");
        }
    }
}
