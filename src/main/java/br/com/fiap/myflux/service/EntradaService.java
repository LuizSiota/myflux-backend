package br.com.fiap.myflux.service;

import br.com.fiap.myflux.model.Entrada;
import br.com.fiap.myflux.repository.EntradaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EntradaService {

    @Autowired
    private EntradaRepository entradaRepository;

    public Entrada save(Entrada entrada){
        return entradaRepository.save(entrada);
    }
    public Entrada findById(Long idEntrada){
        Optional<Entrada> entrada = entradaRepository.findById(idEntrada);
        if (entrada.isPresent()){
            return entrada.get();
        } else {
            throw new RuntimeException("Entrada não encontrada");
        }
    }
    public List<Entrada> getAll(){
        return entradaRepository.findAll();
    }
    public List<Entrada>findByUsuario(Long idUsuario){
        return entradaRepository.findByConta_Usuario_idUsuario(idUsuario);
    }

    public List<Entrada> findByConta(Long idConta) {
        return entradaRepository.findByConta_IdConta(idConta);
    }
    public List<Entrada> findByCategoria(Long idCategoria) {
        return entradaRepository.findByCategoria_IdCategoria(idCategoria);
    }
    public void delete(Long idEntrada){
        Optional<Entrada> entrada = entradaRepository.findById(idEntrada);
        if (entrada.isPresent()){
            entradaRepository.deleteById(idEntrada);
        } else {
            throw new RuntimeException("Entrada não encontrada");
        }
    }
    public Entrada update(Long idEntrada, Entrada entrada) {
        Optional<Entrada> entradaAtual = entradaRepository.findById(idEntrada);
        if (entradaAtual.isPresent()){
            entrada.setIdEntrada(idEntrada);
            entrada.setDataCadastroEntrada(entradaAtual.get().getDataCadastroEntrada());
            return entradaRepository.save(entrada);
        }else {
            throw new RuntimeException("Entrada não encontrada");
        }
    }
}
