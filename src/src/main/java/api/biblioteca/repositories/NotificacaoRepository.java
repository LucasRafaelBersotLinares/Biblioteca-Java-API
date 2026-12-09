package api.biblioteca.repositories;

import api.biblioteca.models.Notificacao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificacaoRepository extends JpaRepository<Notificacao, Integer> {
    List<Notificacao> findByUsuarioIdUsuarioOrderByDataCriacaoDesc(Integer usuarioId);
}
