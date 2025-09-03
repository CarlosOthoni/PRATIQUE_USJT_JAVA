import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class SystemEventos {
    private List<Usuario> usuarios;
    private List<Evento> eventos;

    public SystemEventos() {               /*O OBJETO EVENTO É PUBLICO E SEUS ATRINUDOS SÃO DUAS ARRAYS*/
        usuarios = new ArrayList<>();
        eventos = new ArrayList<>();
    }

    // CRUD Usuário
    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    // CRUD Evento
    public void cadastrarEvento(Evento evento) {
        eventos.add(evento);
    }

    public List<Evento> getEventos() {
        return eventos;
    }

    // Associação usuário <-> evento
    public void inscreverUsuarioNoEvento(int idUsuario, int idEvento) {
        Usuario u = buscarUsuario(idUsuario);
        Evento e = buscarEvento(idEvento);
        if (u != null && e != null) {
            e.adicionarParticipante(u);
        }
    }

    public void cancelarInscricao(int idUsuario, int idEvento) {
        Usuario u = buscarUsuario(idUsuario);
        Evento e = buscarEvento(idEvento);
        if (u != null && e != null) {
            e.removerParticipante(u);
        }
    }

    // Métodos de busca
    public Usuario buscarUsuario(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    public Evento buscarEvento(int id) {
        for (Evento e : eventos) {
            if (e.getId() == id) return e;
        }
        return null;
    }
}

