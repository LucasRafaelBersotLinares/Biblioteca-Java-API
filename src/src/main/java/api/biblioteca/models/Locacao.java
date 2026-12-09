package api.biblioteca.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import javax.xml.crypto.Data;
import java.time.LocalDate;

@Entity
@Table(name = "Locacao")
public class Locacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int idLocacao;

    @JsonBackReference("usuario-locacao")
    @ManyToOne
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "idLivro", nullable = false)
    private Livro livro;

    @NotNull(message = "Locacao precisa ter uma data.")
    @Column
    private LocalDate dataLocacao;

    @NotNull(message = "Locacao precisa ter um numero de renovacao.")
    @Column
    private Integer numeroRenovacao;

    @NotNull(message = "Locacao precisa ter o ID da obra.")
    @Column
    private Integer idObra;

    @NotNull(message = "Locacao precisa ter uma data de devolucao prevista.")
    @Column
    private LocalDate dataPrevistaDevolucao;

    @Column
    private LocalDate dataDevolucao;

    @Column
    private LocalDate dataRetirada;

    @NotBlank(message = "Locacao precisa ter um tipo definido.")
    @Column(nullable = false)
    private String tipoAlocacao;

    public Locacao(){}

    public Locacao(int idLocacao, int idObra, Usuario usuario, Livro livro, LocalDate dataLocacao, Integer numeroRenovacao, LocalDate dataPrevistaDevolucao, LocalDate dataDevolucao, LocalDate dataRetirada, String tipoAlocacao, String tipoRetirada) {
        this.idLocacao = idLocacao;
        this.usuario = usuario;
        this.livro = livro;
        this.idObra = idObra;
        this.dataLocacao = dataLocacao;
        this.numeroRenovacao = numeroRenovacao;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.dataDevolucao = dataDevolucao;
        this.dataRetirada = dataRetirada;
        this.tipoAlocacao = tipoAlocacao;
    }

    public int getIdLocacao() {
        return idLocacao;
    }

    public void setIdLocacao(int idLocacao) {
        this.idLocacao = idLocacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public LocalDate getDateLocacao() {
        return dataLocacao;
    }

    public void setDataLocacao(LocalDate dataLocacao) {
        this.dataLocacao = dataLocacao;
    }

    public Integer getNumeroRenovacao() {
        return numeroRenovacao;
    }

    public void setNumeroRenovacao(Integer numeroRenovacao) {
        this.numeroRenovacao = numeroRenovacao;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public void setDataPrevistaDevolucao(LocalDate dataPrevistaDevolucao) {
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(LocalDate dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public String getTipoAlocacao() {
        return tipoAlocacao;
    }

    public void setTipoAlocacao(String tipoAlocacao) {
        this.tipoAlocacao = tipoAlocacao;
    }

    public int getidObra(){
        return this.idObra;
    }

    public void setidObra(int idObra){
        this.idObra = idObra;
    }
}