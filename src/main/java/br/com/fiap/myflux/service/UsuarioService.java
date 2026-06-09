package br.com.fiap.myflux.service;

import br.com.fiap.myflux.model.Usuario;
import br.com.fiap.myflux.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario save(Usuario usuario){
        return usuarioRepository.save(usuario);
    };
    public Usuario findById(Long idUsuario){
        Optional<Usuario> usuario = usuarioRepository.findById(idUsuario);
        if (usuario.isPresent()){
            return usuario.get();
        } else{
            throw new RuntimeException("Usuário não encontrado! ");
        }
    }
    public List<Usuario> getAll(){
        return usuarioRepository.findAll();
    }
    public void delete(Long idUsuario){
        Optional<Usuario> usuario = usuarioRepository.findById(idUsuario);
        if(usuario.isPresent()){
            usuarioRepository.deleteById(idUsuario);
        } else{
            throw new RuntimeException("Usuário não encontrado! ");
        }
    }
    public Usuario update(Long idUsuario, Usuario usuario){
        Optional<Usuario> usuarioAtual = usuarioRepository.findById(idUsuario);
        if(usuarioAtual.isPresent()){
            return usuarioRepository.save(usuario);
        } else{
            throw new RuntimeException("Usuário não encontrado! ");
        }
    }
    public Usuario login(String email, String senha) {
        Optional<Usuario> usuario = usuarioRepository.findByEmailAndSenha(email, senha);
        if(usuario.isPresent()) {
            return usuario.get();
        } else {
            throw new RuntimeException("Usuário não encontrado!");
        }
    }
}
