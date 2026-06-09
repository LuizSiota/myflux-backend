package br.com.fiap.myflux.service;

import br.com.fiap.myflux.model.Categoria;
import br.com.fiap.myflux.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
    public Categoria findById (Long idCategoria){
        Optional<Categoria> categoria = categoriaRepository.findById(idCategoria);
        if (categoria.isPresent()){
            return categoria.get();
        } else {
            throw new RuntimeException("Categoria não encontrada");
        }
    }
    public List<Categoria> getAll(){
        return categoriaRepository.findAll();
    }

    public List<Categoria> findByUsuario( Long idUsusario){
        return categoriaRepository.findByUsuario_IdUsuario(idUsusario);
    }

    public void delete(Long idCategoria){
        Optional<Categoria> categoria = categoriaRepository.findById(idCategoria);
        if (categoria.isPresent()){
            categoriaRepository.deleteById(idCategoria);
        } else {
            throw new RuntimeException("Categoria não encontrada");
        }
    }
    public Categoria update(Long idCategoria, Categoria categoria){
        Optional<Categoria> categoriaAtual = categoriaRepository.findById(idCategoria);
        if(categoriaAtual.isPresent()){
            categoria.setIdCategoria(idCategoria);
            return categoriaRepository.save(categoria);
        }
        else{
            throw new RuntimeException("Categoria não encontrada");
        }
    }
}
