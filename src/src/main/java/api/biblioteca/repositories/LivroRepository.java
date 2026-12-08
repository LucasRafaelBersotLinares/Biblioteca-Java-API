package api.biblioteca.repositories;

import api.biblioteca.models.Livro;
import api.biblioteca.models.StatusLivro;
import api.biblioteca.models.TipoLivro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro, Integer>{
    boolean existsByObraIdObraAndTipoLivroAndStatus(
            Integer idObra,
            TipoLivro tipoLivro,
            StatusLivro status
    );
    List<Livro> findByObraIdObraAndTipoLivroAndStatus(
            Integer idObra,
            TipoLivro tipoLivro,
            StatusLivro status
    );

    Optional<Livro> findFirstByObraIdObraAndTipoLivroAndStatus(
            Integer idObra,
            TipoLivro tipoLivro,
            StatusLivro status
    );
}
