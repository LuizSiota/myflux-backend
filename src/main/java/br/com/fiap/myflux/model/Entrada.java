package br.com.fiap.myflux.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "T_ENTRADA")
public class Entrada {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_ENTRADA")
    @SequenceGenerator(name = "SEQ_ENTRADA", sequenceName = "SEQ_ENTRADA", allocationSize = 1)
    private Long idEntrada;
    @Column(name = "DS_DESCRICAO_ENTRADA", length = 15, nullable = false)
    private String descricaoEntrada;
    @Column(name = "NR_VALOR_ENTRADA", precision = 15, scale = 2, nullable = false)
    private BigDecimal valorEntrada;
    @Column(name = "DT_DATA_ENTRADA", nullable = false)
    private LocalDate dataEntrada;
    @Column(name = "DT_DATA_CADASTRO_ENT")
    private LocalDateTime dataCadastroEntrada;
    @Column(name = "DS_DESC_DETALHADA_ENT", length = 50)
    private String descDetalhadaEntrada;
    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_CONTA", nullable = false)
    private Conta conta;
    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_CATEGORIA", nullable = false)
    private Categoria categoria;

    public Entrada (Long idEntrada, String descricaoEntrada, BigDecimal valorEntrada, LocalDate dataEntrada, LocalDateTime dataCadastroEntrada, String descDetalhadaEntrada, Conta conta, Categoria categoria){
        this.idEntrada = idEntrada;
        this.descricaoEntrada = descricaoEntrada;
        this.valorEntrada = valorEntrada;
        this.dataEntrada = dataEntrada;
        this.dataCadastroEntrada = dataCadastroEntrada;
        this.descDetalhadaEntrada = descDetalhadaEntrada;
        this.conta = conta;
        this.categoria = categoria;
    }
    public Entrada () {
    }

    public Long getIdEntrada() {
        return idEntrada;
    }

    public void setIdEntrada(Long idEntrada) {
        this.idEntrada = idEntrada;
    }

    public String getDescricaoEntrada() {
        return descricaoEntrada;
    }

    public void setDescricaoEntrada(String descricaoEntrada) {
        this.descricaoEntrada = descricaoEntrada;
    }

    public BigDecimal getValorEntrada() {
        return valorEntrada;
    }

    public void setValorEntrada(BigDecimal valorEntrada) {
        this.valorEntrada = valorEntrada;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public LocalDateTime getDataCadastroEntrada() {
        return dataCadastroEntrada;
    }

    public void setDataCadastroEntrada(LocalDateTime dataCadastroEntrada) {
        this.dataCadastroEntrada = dataCadastroEntrada;
    }

    public String getDescDetalhadaEntrada() {
        return descDetalhadaEntrada;
    }

    public void setDescDetalhadaEntrada(String descDetalhadaEntrada) {
        this.descDetalhadaEntrada = descDetalhadaEntrada;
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
        this.dataCadastroEntrada = LocalDateTime.now();
    }
}
