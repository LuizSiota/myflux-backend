package br.com.fiap.myflux.controller;

import br.com.fiap.myflux.model.Usuario;
import br.com.fiap.myflux.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    //Método para criar um usuário novo o banco
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario save(@RequestBody Usuario usuario){
        return usuarioService.save(usuario);
    }
    //Método para buscar usuário pelo seu código
    @GetMapping("/{idUsuario}")
    @ResponseStatus(HttpStatus.OK)
    public Usuario findById(@PathVariable Long idUsuario){
        return usuarioService.findById(idUsuario);
    }
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Usuario> getAll(){
        return usuarioService.getAll();
    }
    @DeleteMapping("/{idUsuario}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long idUsuario){
        usuarioService.delete(idUsuario);
    }
    @PutMapping("/{idUsuario}")
    @ResponseStatus(HttpStatus.OK)
    public Usuario update(@PathVariable Long idUsuario, @RequestBody Usuario usuario){
        return usuarioService.update(idUsuario, usuario);
    }
    //Método de login
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public Usuario login(@RequestBody Usuario usuario){
        return usuarioService.login(usuario.getEmail(), usuario.getSenha());
    }
}
