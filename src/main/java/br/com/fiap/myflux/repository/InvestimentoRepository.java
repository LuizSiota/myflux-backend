package br.com.fiap.myflux.repository;

import br.com.fiap.myflux.model.Investimento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvestimentoRepository extends JpaRepository<Investimento, Long> {
    List<Investimento> findByConta_IdConta(Long idConta);
    List<Investimento> findByConta_Usuario_IdUsuario(Long idUsuario);
}
