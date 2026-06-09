package br.com.fiap.myflux.model;

import jakarta.persistence.*;

@Entity
@Table(name = "T_CATEGORIA")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_CATEGORIA")
    @SequenceGenerator(name = "SEQ_CATEGORIA", sequenceName = "SEQ_CATEGORIA", allocationSize = 1)
    private Long idCategoria;
    @Column(name = "NM_CATEGORIA", length = 30, nullable = false)
    private String nomeCategoria;
    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_USUARIO", nullable = false)
    private Usuario usuario;

    public Categoria(Long idCategoria, String nomeCategoria, Usuario usuario){
        this.idCategoria = idCategoria;
        this.nomeCategoria = nomeCategoria;
        this.usuario = usuario;
    }
    public Categoria(){}

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNomeCategoria() {
        return nomeCategoria;
    }

    public void setNomeCategoria(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
