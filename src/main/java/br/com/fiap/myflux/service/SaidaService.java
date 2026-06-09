package br.com.fiap.myflux.service;

import br.com.fiap.myflux.model.Saida;
import br.com.fiap.myflux.repository.SaidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SaidaService {

    @Autowired
    private SaidaRepository saidaRepository;

    public Saida save(Saida saida){
        return saidaRepository.save(saida);
    }
    public Saida findById(Long idSaida){
        Optional<Saida> saida = saidaRepository.findById(idSaida);
        if (saida.isPresent()){
            return saida.get();
        } else {
            throw new RuntimeException("Saída não encontrada");
        }
    }
    public List<Saida> getAll(){
        return saidaRepository.findAll();
    }
    public List<Saida> findByUsuario(Long idUsuario){
        return saidaRepository.findByConta_Usuario_IdUsuario(idUsuario);
    }
    public List<Saida> findByConta(Long idConta){
        return saidaRepository.findByConta_IdConta(idConta);
    }
    public List<Saida> findByCategoria(Long idCategoria){
        return saidaRepository.findByCategoria_IdCategoria(idCategoria);
    }
    public void delete(Long idSaida){
        Optional <Saida> saida = saidaRepository.findById(idSaida);
        if (saida.isPresent()){
            saidaRepository.deleteById(idSaida);
        } else {
            throw new RuntimeException("Saída não encontrada");
        }
    }
    public Saida update(Long idSaida, Saida saida) {
        Optional <Saida> saidaAtual = saidaRepository.findById(idSaida);
        if (saidaAtual.isPresent()){
            saida.setIdSaida(idSaida);
            saida.setDataCadastroSaida(saidaAtual.get().getDataCadastroSaida());
            return saidaRepository.save(saida);
        } else {
            throw new RuntimeException("Saída não encontrada");
        }
    }
}
