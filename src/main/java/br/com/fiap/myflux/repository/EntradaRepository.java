package br.com.fiap.myflux.repository;

import br.com.fiap.myflux.model.Entrada;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntradaRepository extends JpaRepository<Entrada, Long> {
    List<Entrada> findByConta_IdConta(Long idConta);
    List<Entrada> findByCategoria_IdCategoria(Long idCategoria);
    List<Entrada> findByConta_Usuario_idUsuario(Long idUsuario);
}
