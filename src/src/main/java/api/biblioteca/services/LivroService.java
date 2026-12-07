package api.biblioteca.services;

import api.biblioteca.controllers.LivroController;
import api.biblioteca.models.Livro;
import api.biblioteca.models.Obra;
import api.biblioteca.repositories.LivroRepository;
import api.biblioteca.repositories.ObraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    private final LivroRepository livroRepository;
    private final ObraRepository obraRepository;

    public LivroService(LivroRepository livroRepository, ObraRepository obraRepository){
        this.livroRepository = livroRepository;
        this.obraRepository = obraRepository;
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Integer id) {
        return livroRepository.findById(id).orElseThrow(() -> new RuntimeException("Nao existe livro com este ID."));
    }

    public Livro salvar(LivroController.CriarLivroRequest request) {
        Obra obra = obraRepository.findById(request.idObra()).orElseThrow(() -> new RuntimeException("Obra nao encontrada."));
        Livro livro = new Livro();
        livro.setObra(obra);
        livro.setStatus(request.statusLivro());
        livro.setTipoLivro(request.tipoLivro());
        return livroRepository.save(livro);
    }

    public Livro atualizar(LivroController.AtualizarLivroRequest request) {
        Livro livro = livroRepository.findById(request.idLivro()).orElseThrow(() -> new RuntimeException("Livro nao encontrado."));
        Obra obra = obraRepository.findById(request.idObra()).orElseThrow(() -> new RuntimeException("Obra nao encontrada."));

        livro.setObra(obra);
        livro.setTipoLivro(request.tipoLivro());
        livro.setStatus(request.statusLivro());

        return livroRepository.save(livro);
    }
}