package br.com.fiap.myflux.controller;

import br.com.fiap.myflux.model.Investimento;
import br.com.fiap.myflux.service.InvestimentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/investimentos")
public class InvestimentoController {

    @Autowired
    private InvestimentoService investimentoService;

    //Método para criar um investimento
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Investimento save(@RequestBody Investimento investimento){
        return investimentoService.save(investimento);
    }
    //Método para buscar investimento por id
    @GetMapping("/{idInvestimento}")
    @ResponseStatus(HttpStatus.OK)
    public Investimento findById(@PathVariable Long idInvestimento){
        return investimentoService.findById(idInvestimento);
    }
    //Método para listar os investimentos
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Investimento> getAll(){
        return investimentoService.getAll();
    }
    //Método para listar investimentos por usuario
    @GetMapping("/usuario/{idUsuario}")
    @ResponseStatus(HttpStatus.OK)
    public List<Investimento> findByUsuario(@PathVariable Long idUsuario){
        return investimentoService.findByUsuario(idUsuario);
    }
    //Método para listar investimento por conta
    @GetMapping("/conta/{idConta}")
    @ResponseStatus(HttpStatus.OK)
    public List<Investimento> findByConta(@PathVariable Long idConta){
        return investimentoService.findByConta(idConta);
    }
    //Método para deletar um investimento
    @DeleteMapping("/{idInvestimento}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long idInvestimento){
        investimentoService.delete(idInvestimento);
    }
    //Método para atualizar o investimento
    @PutMapping("/{idInvestimento}")
    @ResponseStatus(HttpStatus.OK)
    public Investimento update(@PathVariable Long idInvestimento,@RequestBody Investimento investimento) {
        return investimentoService.update(idInvestimento, investimento);
    }
}
