package api.biblioteca.services;

import api.biblioteca.models.FilaLocacao;
import api.biblioteca.models.Livro;
import api.biblioteca.models.Obra;
import api.biblioteca.repositories.ObraRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ObraService {

    private final ObraRepository obraRepository;

    public ObraService(ObraRepository obraRepository){
        this.obraRepository = obraRepository;
    }

    public List<Obra> listarTodas() {
        return obraRepository.findAll();
    }

    public Obra salvar(Obra obra) {
        if(obraRepository.existsByTitulo(obra.getTitulo())){
            throw new IllegalArgumentException("Nao pode ter obras com titulos repetidos.");
        }
        if(obraRepository.existsByIsbn(obra.getIsbn())){
            throw new IllegalArgumentException("Nao pode ter obras com isbn semelhantes.");
        }
        return obraRepository.save(obra);
    }

    public Obra buscarPorId(Integer id) {
        return obraRepository.findById(id).orElseThrow(() -> new RuntimeException("Nao possui obra com este ID."));
    }

    public Obra atualizar(Obra request) {
        Obra obra = buscarPorId(request.getIdObra());

        if (!obra.isAtivo()) {
            throw new IllegalArgumentException("Esta obra está inativa.");
        }
        if (!obra.getTitulo().equals(request.getTitulo()) && obraRepository.existsByTitulo(request.getTitulo())) {
            throw new IllegalArgumentException("Ja existe uma obra com este titulo.");
        }

        if (!obra.getIsbn().equals(request.getIsbn()) && obraRepository.existsByIsbn(request.getIsbn())) {
            throw new IllegalArgumentException("Ja existe uma obra com este ISBN.");
        }

        obra.setTitulo(request.getTitulo());
        obra.setAutor(request.getAutor());
        obra.setEditora(request.getEditora());
        obra.setAnoDePublicacao(request.getAnoDePublicacao());
        obra.setIsbn(request.getIsbn());
        obra.setSinopse(request.getSinopse());
        obra.setCapa(request.getCapa());
        obra.setCategoria(request.getCategoria());
        obra.setQuantidadeFisica(request.getQuantidadeFisica());
        obra.setQuantidadeDigital(request.getQuantidadeDigital());
        obra.setMulta(request.getMulta());

        return obraRepository.save(obra);
    }

    public Obra inativar(Integer id) {
        Obra obra = buscarPorId(id);
        obra.setAtivo(false);
        return obraRepository.save(obra);
    }

    public List<FilaLocacao> listarFilaDaObra(Integer id){
        Obra obra = buscarPorId(id);
        return obra.getFilaEspera();
    }

    public List<Livro> listarLivrosDaObra(Integer id){
        Obra obra = buscarPorId(id);
        return obra.getExemplares();
    }
}