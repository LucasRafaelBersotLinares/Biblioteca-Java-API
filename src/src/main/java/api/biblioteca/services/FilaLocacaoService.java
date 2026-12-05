package api.biblioteca.services;

import api.biblioteca.controllers.FilaController.EntrarFilaRequest;
import api.biblioteca.models.FilaLocacao;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilaLocacaoService {

    public List<FilaLocacao> listarPorObra(int idObra) {
        return null;
    }

    public FilaLocacao listarPorUsuario(int idUsuario) {
        return null;
    }

    public FilaLocacao entrarFilaPorLivro(int idLivro, EntrarFilaRequest request) {
        return null;
    }
}