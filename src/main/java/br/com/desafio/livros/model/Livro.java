package br.com.desafio.livros.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Livro")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Codl")
    private Long codl;

    @NotBlank
    @Size(max = 40)
    @Column(name = "Titulo", length = 40, nullable = false)
    private String titulo;

    @NotBlank
    @Size(max = 40)
    @Column(name = "Editora", length = 40, nullable = false)
    private String editora;

    @NotNull
    @Min(1)
    @Max(9999)
    @Column(name = "Edicao", nullable = false)
    private Integer edicao;

    @NotBlank
    @Pattern(regexp = "\\d{4}", message = "Ano de publicacao deve conter 4 digitos")
    @Column(name = "AnoPublicacao", length = 4, nullable = false)
    private String anoPublicacao;

    @NotNull
    @DecimalMin(value = "0.01")
    @Column(name = "Valor", precision = 12, scale = 2, nullable = false)
    private BigDecimal valor;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "Livro_Autor",
            joinColumns = @JoinColumn(name = "Livro_Codl"),
            inverseJoinColumns = @JoinColumn(name = "Autor_CodAu")
    )
    private Set<Autor> autores = new HashSet<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "Livro_Assunto",
            joinColumns = @JoinColumn(name = "Livro_Codl"),
            inverseJoinColumns = @JoinColumn(name = "Assunto_codAs")
    )
    private Set<Assunto> assuntos = new HashSet<>();

    public Long getCodl() {
        return codl;
    }

    public void setCodl(Long codl) {
        this.codl = codl;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public Integer getEdicao() {
        return edicao;
    }

    public void setEdicao(Integer edicao) {
        this.edicao = edicao;
    }

    public String getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(String anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Set<Autor> getAutores() {
        return autores;
    }

    public void setAutores(Set<Autor> autores) {
        this.autores = autores;
    }

    public Set<Assunto> getAssuntos() {
        return assuntos;
    }

    public void setAssuntos(Set<Assunto> assuntos) {
        this.assuntos = assuntos;
    }
}
