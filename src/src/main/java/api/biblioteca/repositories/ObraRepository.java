package api.biblioteca.repositories;

import api.biblioteca.models.Obra;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ObraRepository extends JpaRepository<Obra, Integer> {
    boolean existsByTitulo(String titulo);
    boolean existsByIsbn(String isbn);
}
