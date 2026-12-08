package api.biblioteca.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "FilaLocacao")
public class FilaLocacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int filaLocacaoId;

    @JsonBackReference("usuario-fila")
    @ManyToOne
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @JsonBackReference("obra-fila")
    @ManyToOne
    @JoinColumn(name = "idObra", nullable = false)
    private Obra obra;

    @Column
    private int dataAviso;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoLivro tipoLivro;

    public FilaLocacao(){}

    public FilaLocacao(Usuario usuario, Obra obra, int dataAviso, TipoLivro tipoLivro) {
        this.usuario = usuario;
        this.obra = obra;
        this.dataAviso = dataAviso;
        this.tipoLivro = tipoLivro;
    }

    public int getId() {
        return filaLocacaoId;
    }


    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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

    public TipoLivro getTipoObra() {
        return tipoLivro;
    }

    public void setTipoObra(TipoLivro tipoLivro) {
        this.tipoLivro = tipoLivro;
    }
}
