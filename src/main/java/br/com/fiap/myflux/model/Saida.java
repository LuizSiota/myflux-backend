package br.com.fiap.myflux.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "T_SAIDA")
public class Saida {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_SAIDA")
    @SequenceGenerator(name = "SEQ_SAIDA", sequenceName = "SEQ_SAIDA", allocationSize = 1)
    private Long idSaida;
    @Column(name = "DS_DESCRICAO_SAIDA", length = 15, nullable = false)
    private String descricaoSaida;
    @Column(name = "NR_VALOR_SAIDA", precision = 15, scale = 2, nullable = false)
    private BigDecimal valorSaida;
    @Column(name = "DT_DATA_SAIDA", nullable = false)
    private LocalDate dataSaida;
    @Column(name = "DT_DATA_CADASTRO_SAIDA", nullable = false)
    private LocalDateTime dataCadastroSaida;
    @Column(name = "DS_DESC_DETALHADA_SAIDA", length = 50)
    private String descDetalhadaSaida;
    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_CONTA", nullable = false)
    private Conta conta;
    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_CATEGORIA", nullable = false)
    private Categoria categoria;

    public Saida(Long idSaida, String descricaoSaida, BigDecimal valorSaida, LocalDate dataSaida, LocalDateTime dataCadastroSaida, String descDetalhadaSaida, Conta conta, Categoria categoria) {
        this.idSaida = idSaida;
        this.descricaoSaida = descricaoSaida;
        this.valorSaida = valorSaida;
        this.dataSaida = dataSaida;
        this.dataCadastroSaida = dataCadastroSaida;
        this.descDetalhadaSaida = descDetalhadaSaida;
        this.conta = conta;
        this.categoria = categoria;
    }
    public Saida (){}

    public Long getIdSaida() {
        return idSaida;
    }

    public void setIdSaida(Long idSaida) {
        this.idSaida = idSaida;
    }

    public String getDescricaoSaida() {
        return descricaoSaida;
    }

    public void setDescricaoSaida(String descricaoSaida) {
        this.descricaoSaida = descricaoSaida;
    }

    public BigDecimal getValorSaida() {
        return valorSaida;
    }

    public void setValorSaida(BigDecimal valorSaida) {
        this.valorSaida = valorSaida;
    }

    public LocalDate getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    public LocalDateTime getDataCadastroSaida() {
        return dataCadastroSaida;
    }

    public void setDataCadastroSaida(LocalDateTime dataCadastroSaida) {
        this.dataCadastroSaida = dataCadastroSaida;
    }

    public String getDescDetalhadaSaida() {
        return descDetalhadaSaida;
    }

    public void setDescDetalhadaSaida(String descDetalhadaSaida) {
        this.descDetalhadaSaida = descDetalhadaSaida;
    }

    public Conta getConta() {
        return conta;
    }

    public void setConta(Conta conta) {
        this.conta = conta;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    @PrePersist
    public void prePersist() {
        this.dataCadastroSaida = LocalDateTime.now();
    }
}
