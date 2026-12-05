package api.biblioteca.models;

public class Locacao {

    private Long idLocacao;
    private Usuario cliente;
    private Livro livro;
    private int dataLocacao;
    private Integer numeroRenovacao;
    private int dataPrevistaDevolucao;
    private int dataDevolucao;
    private int dataRetirada;
    private String tipoAlocacao;

    public Locacao(Long idLocacao, Usuario cliente, Livro livro, int dataLocacao, Integer numeroRenovacao, int dataPrevistaDevolucao, int dataDevolucao, int dataRetirada, String tipoAlocacao, String tipoRetirada) {
        this.idLocacao = idLocacao;
        this.cliente = cliente;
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