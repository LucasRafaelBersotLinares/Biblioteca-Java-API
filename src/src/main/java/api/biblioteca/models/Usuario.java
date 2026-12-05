package api.biblioteca.models;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private int idUsuario;
    private String email;
    private String senha;
    private String nome;
    private String telefone;
    private String token;
    private TipoUsuario tipoUsuario;
    private boolean ativo;

    private List<Locacao> locacoes = new ArrayList<>();
    private List<FilaLocacao> filasReserva = new ArrayList<>();

    public Usuario(int idUsuario, String nome, String email, String senha, String token, TipoUsuario tipoUsuario) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.token = token;
        this.tipoUsuario = tipoUsuario;
        this.ativo = true;
    }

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
