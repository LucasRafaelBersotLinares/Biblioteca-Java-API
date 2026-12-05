package api.biblioteca.models;

import java.util.ArrayList;
import java.util.List;

public class Obra {
    private int idObra;
    private boolean ativo;
    private String titulo;
    private String autor;
    private String editora;
    private int anoDePublicacao;
    private String isbn;
    private String sinopse;
    private String capa;
    private String categoria;
    private int quantidadeFisica;
    private int quantidadeDigital;
    private double multa;

    private List<FilaLocacao> filaEspera = new ArrayList<>();
    private List<Livro> exemplares = new ArrayList<>();

    public Obra(int idObra, String titulo, String autor, String editora, int anoDePublicacao, String isbn, String sinopse, String capa, String categoria, int quantidadeFisica, int quantidadeDigital, double multa) {
        this.idObra = idObra;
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
