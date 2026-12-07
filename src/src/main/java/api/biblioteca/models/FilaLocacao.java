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

    @NotBlank(message = "Fila locacao precisa ter um tipo definido.")
    @Column
    private String tipoObra;

    public FilaLocacao(){}

    public FilaLocacao(Usuario usuario, Obra obra, int dataAviso, String tipoObra) {
        this.usuario = usuario;
        this.obra = obra;
        this.dataAviso = dataAviso;
        this.tipoObra = tipoObra;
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

    public String getTipoObra() {
        return tipoObra;
    }

    public void setTipoObra(String tipoObra) {
        this.tipoObra = tipoObra;
    }
}
