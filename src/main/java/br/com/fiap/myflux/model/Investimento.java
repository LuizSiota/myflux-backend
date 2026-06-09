package br.com.fiap.myflux.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "T_INVESTIMENTOS")
public class Investimento {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_INVESTIMENTO")
    @SequenceGenerator(name = "SEQ_INVESTIMENTO", sequenceName = "SEQ_INVESTIMENTO", allocationSize = 1)
    private Long idInvestimento;
    @Column(name = "NM_INVESTIMENTO", length = 20, nullable = false)
    private String nomeInvestimento;
    @Column(name = "VL_INVESTIMENTO", precision = 15, scale = 2, nullable = false)
    private BigDecimal valorInvestimento;
    @Column(name = "DT_INICIO", nullable = false)
    private LocalDate dataInicio;
    @Column(name = "DT_TERMINO")
    private LocalDate dataTermino;
    @Column(name = "DT_CADASTRO_INV")
    private LocalDateTime dataCadastroInvestimento;
    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_CONTA", nullable = false)
    private Conta conta;

    public Investimento(Long idInvestimento, String nomeInvestimento, BigDecimal valorInvestimento, LocalDate dataInicio, LocalDate dataTermino, LocalDateTime dataCadastroInvestimento, Conta conta){
        this.idInvestimento = idInvestimento;
        this.nomeInvestimento = nomeInvestimento;
        this.valorInvestimento = valorInvestimento;
        this.dataInicio = dataInicio;
        this.dataTermino = dataTermino;
        this.dataCadastroInvestimento = dataCadastroInvestimento;
        this.conta = conta;
    }
    public Investimento(){}

    public Long getIdInvestimento() {
        return idInvestimento;
    }

    public void setIdInvestimento(Long idInvestimento) {
        this.idInvestimento = idInvestimento;
    }

    public String getNomeInvestimento() {
        return nomeInvestimento;
    }

    public void setNomeInvestimento(String nomeInvestimento) {
        this.nomeInvestimento = nomeInvestimento;
    }

    public BigDecimal getValorInvestimento() {
        return valorInvestimento;
    }

    public void setValorInvestimento(BigDecimal valorInvestimento) {
        this.valorInvestimento = valorInvestimento;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataTermino() {
        return dataTermino;
    }

    public void setDataTermino(LocalDate dataTermino) {
        this.dataTermino = dataTermino;
    }

    public LocalDateTime getDataCadastroInvestimento() {
        return dataCadastroInvestimento;
    }

    public void setDataCadastroInvestimento(LocalDateTime dataCadastroInvestimento) {
        this.dataCadastroInvestimento = dataCadastroInvestimento;
    }

    public Conta getConta() {
        return conta;
    }

    public void setConta(Conta conta) {
        this.conta = conta;
    }
    @PrePersist
    public void prePersist() {
        this.dataCadastroInvestimento = LocalDateTime.now();
    }
}
