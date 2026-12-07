package api.biblioteca.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Obra")
public class Obra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int idObra;

    @NotBlank(message = "Obra precisa ter titulo.")
    @Column(nullable = false, unique = true)
    private String titulo;

    @NotBlank(message = "Obra precisa ter autor.")
    @Column(nullable = false)
    private String autor;

    @NotBlank(message = "Obra precisa ter editora.")
    @Column(nullable = false)
    private String editora;

    @NotNull(message = "Obra precisa ter ano de publicacao.")
    @Column(nullable = false)
    private Integer anoDePublicacao;

    @NotBlank(message = "Obra precisa ter ISBN.")
    @Column(nullable = false, unique = true)
    private String isbn;

    @NotBlank(message = "Obra precisa ter sinopse.")
    @Column(nullable = false)
    private String sinopse;

    @NotBlank(message = "Obra precisa ter capa.")
    @Column(nullable = false)
    private String capa;

    @NotBlank(message = "Obra precisa ter categoria.")
    @Column(nullable = false)
    private String categoria;

    @NotNull(message = "Obra precisa ter uma quantidade de obras fisicas, nem que seja zero.")
    @Column(nullable = false)
    private Integer quantidadeFisica;

    @NotNull(message = "Obra precisa ter uma quantidade de obras digitais, nem que seja zero.")
    @Column(nullable = false)
    private Integer quantidadeDigital;

    @NotNull(message = "Obra precisa ter uma valor pre-definido para multa.")
    @Column(nullable = false)
    private double multa;

    @Column(nullable = false)
    private boolean ativo = true;

    @JsonManagedReference("obra-fila")
    @OneToMany(mappedBy = "obra")
    private List<FilaLocacao> filaEspera = new ArrayList<>();

    @JsonManagedReference("obra-exemplar")
    @OneToMany(mappedBy = "obra")
    private List<Livro> exemplares = new ArrayList<>();

    public Obra(){}

    public Obra(String titulo, String autor, String editora, Integer anoDePublicacao, String isbn, String sinopse, String capa, String categoria, Integer quantidadeFisica, Integer quantidadeDigital, double multa) {
        this.titulo = titulo;
        this.ativo = true;
        this.autor = autor;
        this.editora = editora;
        this.anoDePublicacao = anoDePublicacao;
        this.isbn = isbn;
        this.sinopse = sinopse;
        this.capa = capa;
        this.categoria = categoria;
        this.quantidadeFisica = quantidadeFisica;
        this.quantidadeDigital = quantidadeDigital;
        this.multa = multa;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public int getIdObra() {
        return idObra;
    }

    public void setIdObra(int idObra) {
        this.idObra = idObra;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public Integer getAnoDePublicacao() {
        return anoDePublicacao;
    }

    public void setAnoDePublicacao(Integer anoDePublicacao) {
        this.anoDePublicacao = anoDePublicacao;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public String getCapa() {
        return capa;
    }

    public void setCapa(String capa) {
        this.capa = capa;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Integer getQuantidadeFisica() {
        return quantidadeFisica;
    }

    public void setQuantidadeFisica(Integer quantidadeFisica) {
        this.quantidadeFisica = quantidadeFisica;
    }

    public Integer getQuantidadeDigital() {
        return quantidadeDigital;
    }

    public void setQuantidadeDigital(Integer quantidadeDigital) {
        this.quantidadeDigital = quantidadeDigital;
    }

    public double getMulta() {
        return multa;
    }

    public void setMulta(double multa) {
        this.multa = multa;
    }

    public List<Livro> getExemplares() {
        return exemplares;
    }

    public void setExemplares(List<Livro> exemplares) {
        this.exemplares = exemplares;
    }

    public List<FilaLocacao> getFilaEspera() {
        return filaEspera;
    }

    public void setFilaEspera(List<FilaLocacao> filaEspera) {
        this.filaEspera = filaEspera;
    }
}
