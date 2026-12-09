package api.biblioteca.services;

import api.biblioteca.models.Notificacao;
import api.biblioteca.models.Usuario;
import api.biblioteca.repositories.NotificacaoRepository;
import api.biblioteca.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificacaoService {

    private final NotificacaoRepository notificacaoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public NotificacaoService(NotificacaoRepository notificacaoRepository){
        this.notificacaoRepository = notificacaoRepository;
    }

    public void criarNotificacao(Integer usuarioId, String mensagem) {

        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Notificacao notificacao = new Notificacao();

        notificacao.setUsuario(usuario);
        notificacao.setMensagem(mensagem);
        notificacao.setLida(false);
        notificacao.setDataCriacao(LocalDate.now());

        notificacaoRepository.save(notificacao);
    }

    public List<Notificacao> buscarNotificacoes(Integer usuarioId) {
        return notificacaoRepository.findByUsuarioIdUsuarioOrderByDataCriacaoDesc(usuarioId);
    }
}
