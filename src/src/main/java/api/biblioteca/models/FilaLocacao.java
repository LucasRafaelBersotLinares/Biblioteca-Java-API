package api.biblioteca.models;

public class FilaLocacao {
    private int filaLocacaoId;
    private Usuario cliente;
    private Obra obra;
    private int dataAviso;
    private String tipoObra;

    public FilaLocacao(Usuario cliente, Obra obra, int dataAviso, String tipoObra) {
        this.cliente = cliente;
        this.obra = obra;
        this.dataAviso = dataAviso;
        this.tipoObra = tipoObra;
    }

    public int getId() {
        return filaLocacaoId;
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

    public int getDataAviso() {
        return dataAviso;
    }

    public void setDataAviso(int dataAviso) {
        this.dataAviso = dataAviso;
    }

    public String getTipoObra() {
        return tipoObra;
    }

    public void setTipoObra(String tipoObra) {
        this.tipoObra = tipoObra;
    }
}
