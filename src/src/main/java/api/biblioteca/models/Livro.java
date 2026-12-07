package api.biblioteca.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "Livro")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int idLivro;

    @JsonBackReference("obra-exemplar")
    @ManyToOne
    @JoinColumn(name = "idObra", nullable = false)
    private Obra obra;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoLivro tipoLivro;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusLivro status;

    public Livro(){}

    public Livro(Obra obra, TipoLivro tipoLivro, StatusLivro status) {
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