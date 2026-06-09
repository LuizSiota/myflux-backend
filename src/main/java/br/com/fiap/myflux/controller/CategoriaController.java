package br.com.fiap.myflux.controller;




import br.com.fiap.myflux.model.Categoria;
import br.com.fiap.myflux.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.DeleteExchange;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    //Método para criar categoria
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Categoria save(@RequestBody Categoria categoria) {
        return categoriaService.save(categoria);
    }
    //Método para buscar caegoria por id
    @GetMapping("/{idCategoria}")
    @ResponseStatus(HttpStatus.OK)
    public Categoria findById(@PathVariable Long idCategoria){
        return categoriaService.findById(idCategoria);
    }
    //Método para listar categorias
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Categoria> getAll(){
        return categoriaService.getAll();
    }
    //Método para listar categorias por usuário
    @GetMapping("/usuario/{idUsuario}")
    @ResponseStatus(HttpStatus.OK)
    public List<Categoria> findByUsuario(@PathVariable Long idUsuario){
        return categoriaService.findByUsuario(idUsuario);
    }
    //Método para deletar uma categoria
    @DeleteMapping("/{idCategoria}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long idCategoria){
        categoriaService.delete(idCategoria);
    }
    //Método para atualizar uma categoria
    @PutMapping("/{idCategoria}")
    @ResponseStatus(HttpStatus.OK)
    public Categoria update(@PathVariable Long idCategoria,@RequestBody Categoria categoria){
        return categoriaService.update(idCategoria, categoria);
    }
}
