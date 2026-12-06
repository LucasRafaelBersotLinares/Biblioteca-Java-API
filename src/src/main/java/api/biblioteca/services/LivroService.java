package api.biblioteca.services;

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

    public Livro salvar(Livro livro) {
        Obra obra = obraRepository.findById(livro.getObra().getIdObra()).orElseThrow(() -> new RuntimeException("Obra nao encontrada."));
        livro.setObra(obra);
        return livroRepository.save(livro);
    }

    public Livro atualizar(Livro request) {
        Livro livro = livroRepository.findById(request.getIdLivro()).orElseThrow(() -> new RuntimeException("Livro nao encontrado."));
        Obra obra = obraRepository.findById(request.getObra().getIdObra()).orElseThrow(() -> new RuntimeException("Obra nao encontrada."));

        livro.setObra(obra);
        livro.setTipoLivro(request.getTipoLivro());
        livro.setStatus(request.getStatus());

        return livroRepository.save(livro);
    }
}