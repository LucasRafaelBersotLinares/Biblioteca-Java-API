package api.biblioteca.models;

public class Locacao {

    private String tipoTirada;
    private Long idLocacao;
    private Usuario cliente;
    private Livro livro;
    private LocalDate dataLocacao;
    private Integer numeroRenovacao;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private LocalDate dataRetirada;
    private String tipoAlocacao;
    private String tipoRetirada;


    public Locacao(Long idLocacao, Usuario cliente, Livro livro, LocalDate dataLocacao, Integer numeroRenovacao, LocalDate dataPrevistaDevolucao, LocalDate dataDevolucao, LocalDate dataRetirada, String tipoAlocacao, String tipoRetirada) {
        this.idLocacao = idLocacao;
        this.cliente = cliente;
        this.livro = livro;
        this.dataLocacao = dataLocacao;
        this.numeroRenovacao = numeroRenovacao;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.dataDevolucao = dataDevolucao;
        this.dataRetirada = dataRetirada;
        this.tipoAlocacao = tipoAlocacao;
        this.tipoTirade = tipoRetirada;
    }

    public Long getIdLocacao() {
        return idLocacao;
    }

    public void setIdLocacao(Long idLocacao) {
        this.idLocacao = idLocacao;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public void setCliente(Usuario cliente) {
        this.cliente = cliente;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public LocalDate getDataLocacao() {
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

    public String getTipoRetirada() {
        return tipoTirade;
    }

    public void setTipoRetirada(String tipoRetirada) {
        this.tipoTirade = tipoRetirada;
    }
}