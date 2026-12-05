package api.biblioteca.models;

public class FilaLocacao {
    private number FilaLocacaoId;
    private Usuario cliente;
    private Obra obra;
    private LocalDate dataAviso;
    private String tipoObra;

    public FilaLocacao(Usuario cliente, Obra obra, LocalDate dataAviso, String tipoObra) {
        this.cliente = cliente;
        this.obra = obra;
        this.dataAviso = dataAviso;
        this.tipoObra = tipoObra;
    }

    public FilaLocacaoId getId() {
        return id;
    }

    public void setId(FilaLocacaoId id) {
        this.id = id;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public void setCliente(Usuario cliente) {
        this.cliente = cliente;
    }

    public Obra getObra() {
        return obra;
    }

    public void setObra(Obra obra) {
        this.obra = obra;
    }

    public LocalDate getDataAviso() {
        return dataAviso;
    }

    public void setDataAviso(LocalDate dataAviso) {
        this.dataAviso = dataAviso;
    }

    public String getTipoObra() {
        return tipoObra;
    }

    public void setTipoObra(String tipoObra) {
        this.tipoObra = tipoObra;
    }
}
