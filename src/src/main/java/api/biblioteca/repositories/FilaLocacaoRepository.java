package api.biblioteca.repositories;

import api.biblioteca.models.FilaLocacao;
import api.biblioteca.models.TipoLivro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FilaLocacaoRepository extends JpaRepository<FilaLocacao, Integer>{
    Optional<FilaLocacao> findFirstByObra_IdObraAndTipoLivroOrderByFilaLocacaoIdAsc(
            int idObra,
            TipoLivro tipoObra
    );
}
