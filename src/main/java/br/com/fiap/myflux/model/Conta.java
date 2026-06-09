package br.com.fiap.myflux.model;

import jakarta.persistence.*;

import java.util.Locale;

@Entity
@Table(name = "T_CONTA_BANCARIA")
public class Conta {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_CONTA_BANCARIA")
    @SequenceGenerator(name = "SEQ_CONTA_BANCARIA", sequenceName = "SEQ_CONTA_BANCARIA", allocationSize = 1)
    private Long idConta;
    @Column(name = "NM_BANCO", length = 30, nullable = false)
    private String nomeBanco;
    @Column(name = "NR_AGENCIA", length = 10, nullable = false)
    private String agencia;
    @Column(name = "NR_CONTA", length = 15, nullable = false)
    private String numeroConta;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_USUARIO", nullable = false)
    private Usuario usuario;

    public Conta(Long idConta, String nomeBanco, String agencia, String numeroConta, Usuario usuario) {
        this.idConta = idConta;
        this.nomeBanco = nomeBanco;
        this.agencia = agencia;
        this.numeroConta = numeroConta;
        this.usuario = usuario;
    }
    public Conta(){}

    public Long getIdConta() {
        return idConta;
    }

    public void setIdConta(Long idConta) {
        this.idConta = idConta;
    }

    public String getNomeBanco() {
        return nomeBanco;
    }

    public void setNomeBanco(String nomeBanco) {
        this.nomeBanco = nomeBanco;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
