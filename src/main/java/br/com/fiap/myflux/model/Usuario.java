package br.com.fiap.myflux.model;

import jakarta.persistence.*;

@Entity
@Table(name = "T_USUARIO")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_USUARIO")
    @SequenceGenerator(name = "SEQ_USUARIO", sequenceName = "SEQ_USUARIO", allocationSize = 1)
    private Long idUsuario;

    @Column(name = "NM_USUARIO", length = 15, nullable = false)
    private String nome;
    @Column(name = "TX_EMAIL_USUARIO", length = 30, nullable = false)
    private String email;
    @Column(name = "TX_SENHA", length = 15, nullable = false)
    private String senha;

    public Usuario(Long idUsuario, String nome, String email, String senha){
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }
    public Usuario(){
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
