package api.biblioteca.services;

import api.biblioteca.controllers.AlocacaoController.AlocarRequest;
import api.biblioteca.models.Locacao;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocacaoService {

    public List<Locacao> listarTodas() {
        return null;
    }

    public Locacao buscarPorId(Long id) {
        return null;
    }

    public Locacao listarPorObra(Long idObra) {
        return null;
    }

    public Locacao alocar(AlocarRequest request) {
        return null;
    }

    public Locacao renovar(int id) {
        return null;
    }

    public Locacao devolver(int id) {
        return null;
    }

    public Locacao listarPorUsuario(int id) {
        return null;
    }
}