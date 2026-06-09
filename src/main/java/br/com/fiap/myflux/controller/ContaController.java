package br.com.fiap.myflux.controller;

import br.com.fiap.myflux.model.Conta;
import br.com.fiap.myflux.service.ContaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contas")
public class ContaController {

    @Autowired
    private ContaService contaService;

    //Método para criar uma conta bancária nova
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Conta save(@RequestBody Conta conta) {
        return contaService.save(conta);
    }
    //Método para buscar uma conta pelo código
    @GetMapping("/{idConta}")
    @ResponseStatus(HttpStatus.OK)
    public Conta findById(@PathVariable Long idConta){
        return contaService.findById(idConta);
    }
    //Método para listar contas
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Conta> getAll(){
        return contaService.getAll();
    }
    //Método para listar contas pelo usuário
    @GetMapping("/usuario/{idUsuario}")
    @ResponseStatus(HttpStatus.OK)
    public List<Conta> findByUsuario(@PathVariable Long idUsuario){
        return contaService.findByUsuario(idUsuario);
    }
    //Método para deletar uma conta bancária
    @DeleteMapping("/{idConta}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long idConta){
        contaService.delete(idConta);
    }
    //Método para atualizar uma conta bancária
    @PutMapping("/{idConta}")
    @ResponseStatus(HttpStatus.OK)
    public Conta update(@PathVariable Long idConta,@RequestBody Conta conta){
        return contaService.update(idConta, conta);
    }
}
