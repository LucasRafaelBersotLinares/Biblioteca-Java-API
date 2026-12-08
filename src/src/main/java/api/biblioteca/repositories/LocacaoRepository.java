package api.biblioteca.repositories;

import api.biblioteca.models.Locacao;
import api.biblioteca.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LocacaoRepository extends JpaRepository<Locacao, Integer> {
    List<Locacao> getByidObra(int idObra);
    List<Locacao> getByusuario(Usuario usuario);
}
