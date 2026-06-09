package br.com.fiap.myflux.repository;

import br.com.fiap.myflux.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ContaRepository extends JpaRepository<Conta, Long> {
    List<Conta> findByUsuario_IdUsuario(Long idUsuario);
}
