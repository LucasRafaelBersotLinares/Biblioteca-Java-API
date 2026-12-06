package api.biblioteca.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "Locacao")
public class Locacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long idLocacao;

    @ManyToOne
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "idLivro", nullable = false)
    private Livro livro;

    @NotNull(message = "Locacao precisa ter uma data.")
    @Column
    private int dataLocacao;

    @NotNull(message = "Locacao precisa ter um numero de renovacao.")
    @Column
    private Integer numeroRenovacao;

    @NotNull(message = "Locacao precisa ter uma data de devolucao prevista.")
    @Column
    private int dataPrevistaDevolucao;

    @Column
    private int dataDevolucao;

    @Column
    private int dataRetirada;

    @NotBlank(message = "Locacao precisa ter um tipo definido.")
    @Column(nullable = false)
    private String tipoAlocacao;

    public Locacao(){}

    public Locacao(Long idLocacao, Usuario usuario, Livro livro, int dataLocacao, Integer numeroRenovacao, int dataPrevistaDevolucao, int dataDevolucao, int dataRetirada, String tipoAlocacao, String tipoRetirada) {
        this.idLocacao = idLocacao;
        this.usuario = usuario;
        this.livro = livro;
        this.dataLocacao = dataLocacao;
        this.numeroRenovacao = numeroRenovacao;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.dataDevolucao = dataDevolucao;
        this.dataRetirada = dataRetirada;
        this.tipoAlocacao = tipoAlocacao;
    }

    public Long getIdLocacao() {
        return idLocacao;
    }

    public void setIdLocacao(Long idLocacao) {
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

    public int getDataLocacao() {
        return dataLocacao;
    }

    public void setDataLocacao(int dataLocacao) {
        this.dataLocacao = dataLocacao;
    }

    public Integer getNumeroRenovacao() {
        return numeroRenovacao;
    }

    public void setNumeroRenovacao(Integer numeroRenovacao) {
        this.numeroRenovacao = numeroRenovacao;
    }

    public int getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public void setDataPrevistaDevolucao(int dataPrevistaDevolucao) {
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public int getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(int dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public int getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(int dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public String getTipoAlocacao() {
        return tipoAlocacao;
    }

    public void setTipoAlocacao(String tipoAlocacao) {
        this.tipoAlocacao = tipoAlocacao;
    }

}