package br.com.fiap.myflux.repository;

import br.com.fiap.myflux.model.Saida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SaidaRepository extends JpaRepository<Saida, Long> {
    List<Saida> findByConta_IdConta(Long idConta);
    List<Saida> findByCategoria_IdCategoria(Long idCategoria);
    List<Saida> findByConta_Usuario_IdUsuario(Long idUsuario);
}
