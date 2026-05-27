package br.com.desafio.livros.dto;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

public class LivroRequest {

    @NotBlank
    @Size(max = 40)
    private String titulo;

    @NotBlank
    @Size(max = 40)
    private String editora;

    @NotNull
    @Min(1)
    @Max(9999)
    private Integer edicao;

    @NotBlank
    @Pattern(regexp = "\\d{4}")
    private String anoPublicacao;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal valor;

    @NotEmpty
    private Set<Long> autoresIds = new HashSet<>();

    @NotEmpty
    private Set<Long> assuntosIds = new HashSet<>();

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

    public Set<Long> getAutoresIds() {
        return autoresIds;
    }

    public void setAutoresIds(Set<Long> autoresIds) {
        this.autoresIds = autoresIds;
    }

    public Set<Long> getAssuntosIds() {
        return assuntosIds;
    }

    public void setAssuntosIds(Set<Long> assuntosIds) {
        this.assuntosIds = assuntosIds;
    }
}
