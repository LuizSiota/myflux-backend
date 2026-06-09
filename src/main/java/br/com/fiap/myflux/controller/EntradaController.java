package br.com.fiap.myflux.controller;

import br.com.fiap.myflux.model.Entrada;
import br.com.fiap.myflux.service.EntradaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entradas")
public class EntradaController {

    @Autowired
    private EntradaService entradaService;

    //Método para criar uma entrada
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Entrada save(@RequestBody Entrada entrada){
        return entradaService.save(entrada);
    }
    //Método para buscar uma entrada por id
    @GetMapping("/{idEntrada}")
    @ResponseStatus(HttpStatus.OK)
    public Entrada findById(@PathVariable Long idEntrada){
        return entradaService.findById(idEntrada);
    }
    //Método para listar todas entradas
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Entrada> getAll(){
        return entradaService.getAll();
    }
    //Método para listar entradas por usuário
    @GetMapping("/usuario/{idUsuario}")
    @ResponseStatus(HttpStatus.OK)
    public List<Entrada> findByUsuario(@PathVariable Long idUsuario){
        return entradaService.findByUsuario(idUsuario);
    }
    //Método para listar entrada por conta bancária
    @GetMapping("/conta/{idConta}")
    @ResponseStatus(HttpStatus.OK)
    public List<Entrada> findByConta(@PathVariable Long idConta){
        return entradaService.findByConta(idConta);
    }
    //Método para listar entrada por categoria
    @GetMapping("/categoria/{idCategoria}")
    @ResponseStatus(HttpStatus.OK)
    public List<Entrada> findByCategoria(@PathVariable Long idCategoria){
        return entradaService.findByCategoria(idCategoria);
    }
    //Método para excluir uma entrada
    @DeleteMapping("/{idEntrada}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long idEntrada){
        entradaService.delete(idEntrada);
    }
    //Método para atualizar uma entrada
    @PutMapping("/{idEntrada}")
    @ResponseStatus(HttpStatus.OK)
    public Entrada update(@PathVariable Long idEntrada, @RequestBody Entrada entrada){
        return entradaService.update(idEntrada, entrada);
    }
}
