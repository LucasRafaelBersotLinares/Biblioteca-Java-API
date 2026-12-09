package api.biblioteca.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int idUsuario;

    @NotBlank(message = "Deve passar o email.")
    @Email(message = "Deve ter um email com o formato aceito.")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Deve passar a senha.")
    @Column(nullable = false)
    private String senha;

    @NotBlank(message = "Deve passar o nome.")
    @Column(nullable = false)
    private String nome;

    @Column(unique = true)
    private String token;

    @NotNull(message = "Deve passar algum valor no tipo de Usuario: ADMINISTRADOR, OPERADOR, CLIENTE.")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoUsuario tipoUsuario;

    @Column(nullable = false)
    private boolean ativo = true;

    @JsonManagedReference("usuario-notificacao")
    @OneToMany(mappedBy = "usuario")
    private List<Notificacao> notificacoes;

    @JsonManagedReference("usuario-locacao")
    @OneToMany(mappedBy = "usuario")
    private List<Locacao> locacoes = new ArrayList<>();

    @JsonManagedReference("usuario-fila")
    @OneToMany(mappedBy = "usuario")
    private List<FilaLocacao> filasReserva = new ArrayList<>();

    public Usuario(){}

    public Usuario(String nome, String email, String senha, String token, TipoUsuario tipoUsuario) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.token = token;
        this.tipoUsuario = tipoUsuario;
        this.ativo = true;
    }

    public boolean isAtivo() {return ativo;}

    public void setAtivo(boolean ativo) {this.ativo = ativo;}

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public List<Locacao> getLocacoes() {
       return locacoes;
    }

    public void setLocacoes(List<Locacao> locacoes) {
        this.locacoes = locacoes;
    }

    public List<FilaLocacao> getFilasReserva() {
        return filasReserva;
    }

    public void setFilasReserva(List<FilaLocacao> filasReserva) {
        this.filasReserva = filasReserva;
    }
}
