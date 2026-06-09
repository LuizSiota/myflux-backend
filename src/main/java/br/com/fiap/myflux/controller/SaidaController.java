package br.com.fiap.myflux.controller;

import br.com.fiap.myflux.model.Saida;
import br.com.fiap.myflux.service.SaidaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saidas")
public class SaidaController {

    @Autowired
    private SaidaService saidaService;

    //Método para criar uma saída
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Saida save(@RequestBody Saida saida){
        return saidaService.save(saida);
    }
    //Método pra buscar uma saída por id
    @GetMapping("/{idSaida}")
    @ResponseStatus(HttpStatus.OK)
    public Saida findById(@PathVariable Long idSaida){
        return saidaService.findById(idSaida);
    }
    //Método para listar todas as saídas
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Saida> getAll(){
        return saidaService.getAll();
    }
    //Método para listar as saídas de um usuário
    @GetMapping("/usuario/{idUsuario}")
    @ResponseStatus(HttpStatus.OK)
    public List<Saida> findByUsuario(@PathVariable Long idUsuario){
        return saidaService.findByUsuario(idUsuario);
    }
    //Método para listar saídas por conta bancária
    @GetMapping("/conta/{idConta}")
    @ResponseStatus(HttpStatus.OK)
    public List<Saida> findByConta(@PathVariable Long idConta){
        return saidaService.findByConta(idConta);
    }
    //Método para listar saídas por categoria
    @GetMapping("/categoria/{idCategoria}")
    @ResponseStatus(HttpStatus.OK)
    public List<Saida> findByCategoria(@PathVariable Long idCategoria) {
        return saidaService.findByConta(idCategoria);
    }
    //Método para deletar uma saída
    @DeleteMapping("/{idSaida}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long idSaida){
        saidaService.delete(idSaida);
    }
    //Método para atualizar uma saída
    @PutMapping("/{idSaida}")
    @ResponseStatus(HttpStatus.OK)
    public Saida update(@PathVariable Long idSaida, @RequestBody Saida saida){
        return saidaService.update(idSaida, saida);
    }
}
