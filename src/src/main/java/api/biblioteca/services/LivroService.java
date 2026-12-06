package api.biblioteca.services;

import api.biblioteca.models.Livro;
import api.biblioteca.repositories.LivroRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Integer id) {
        return livroRepository.findById(id).orElseThrow(() -> new RuntimeException("Nao existe livro com este ID."));
    }

    public Livro salvar(Livro livro) {


        return null;
    }

    public Livro atualizar(Livro livro) {


        return null;
    }

    public Livro listarPorObra(Integer idObra) {


        return null;
    }
}