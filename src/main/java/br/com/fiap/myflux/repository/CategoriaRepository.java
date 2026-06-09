package br.com.fiap.myflux.repository;

import br.com.fiap.myflux.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    List<Categoria> findByUsuario_IdUsuario(Long idUsuario);
}
