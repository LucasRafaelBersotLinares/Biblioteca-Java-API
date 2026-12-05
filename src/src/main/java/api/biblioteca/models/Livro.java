package api.biblioteca.models;

public class Livro {
    private int idLivro;
    private Obra obra;
    private TipoLivro tipoLivro;
    private StatusLivro status;

    public Livro(int idLivro, Obra obra, TipoLivro tipoLivro, StatusLivro status) {
        this.idLivro = idLivro;
        this.obra = obra;
        this.tipoLivro = tipoLivro;
        this.status = status;
    }

    public int getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }

    public Obra getObra() {
        return obra;
    }

    public void setObra(Obra obra) {
        this.obra = obra;
    }

    public TipoLivro getTipoLivro() {
        return tipoLivro;
    }

    public void setTipoLivro(TipoLivro tipoLivro) {
        this.tipoLivro = tipoLivro;
    }

    public StatusLivro getStatus() {
        return status;
    }

    public void setStatus(StatusLivro status) {
        this.status = status;
    }
}