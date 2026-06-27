package br.ufal.ic.p2.jackut.services;

import br.ufal.ic.p2.jackut.exceptions.*;
import br.ufal.ic.p2.jackut.models.JackutData;
import br.ufal.ic.p2.jackut.models.Usuario;
import java.util.UUID;

public class ContaService {
    private JackutData db;

    public ContaService(JackutData db) { this.db = db; }

    public Usuario buscarUsuario(String login) throws UsuarioNaoEncontradoException {
        if (!db.getUsuarios().containsKey(login)) throw new UsuarioNaoEncontradoException("Usuário não cadastrado.");
        return db.getUsuarios().get(login);
    }

    public Usuario buscarUsuarioLogado(String sessionId) throws UsuarioNaoEncontradoException {
        String login = db.getSessoes().get(sessionId);
        if (login == null) throw new UsuarioNaoEncontradoException("Usuário não cadastrado.");
        return buscarUsuario(login);
    }

    public void criarUsuario(String login, String senha, String nome) throws JackutException {
        if (login == null || login.trim().isEmpty()) throw new UsuarioInvalidoException("Login inválido.");
        if (senha == null || senha.trim().isEmpty()) throw new UsuarioInvalidoException("Senha inválida.");
        if (db.getUsuarios().containsKey(login)) throw new UsuarioJaExisteException("Conta com esse nome já existe.");
        db.getUsuarios().put(login, new Usuario(login, senha, nome));
    }

    public String abrirSessao(String login, String senha) throws LoginInvalidoException {
        if (login == null || senha == null || login.trim().isEmpty() || senha.trim().isEmpty()) {
            throw new LoginInvalidoException("Login ou senha inválidos.");
        }
        Usuario u = db.getUsuarios().get(login);
        if (u == null || !u.getSenha().equals(senha)) throw new LoginInvalidoException("Login ou senha inválidos.");

        String sessionId = UUID.randomUUID().toString();
        db.getSessoes().put(sessionId, login);
        return sessionId;
    }

    public String getAtributo(String login, String atributo) throws JackutException {
        return buscarUsuario(login).getAtributo(atributo);
    }

    public void editarPerfil(String sessionId, String atributo, String valor) throws JackutException {
        buscarUsuarioLogado(sessionId).editarPerfil(atributo, valor);
    }

    public void removerUsuario(String sessionId) throws JackutException {
        String login = buscarUsuarioLogado(sessionId).getLogin();

        java.util.List<String> comunidadesRemovidas = processarComunidadesDo(login);
        limparRastrosNaRede(login, comunidadesRemovidas);
        destruirCredenciais(login);
    }

    private java.util.List<String> processarComunidadesDo(String login) {
        java.util.List<String> comunidadesRemover = new java.util.ArrayList<>();

        for (br.ufal.ic.p2.jackut.models.Comunidade c : db.getComunidades().values()) {
            if (c.getDono().equals(login)) {
                comunidadesRemover.add(c.getNome());
            } else {
                c.getMembros().remove(login);
            }
        }

        for (String cNome : comunidadesRemover) {
            db.getComunidades().remove(cNome);
        }
        return comunidadesRemover;
    }

    private void limparRastrosNaRede(String login, java.util.List<String> comunidadesRemovidas) {
        for (Usuario u : db.getUsuarios().values()) {
            if (u.getLogin().equals(login)) continue;
            u.limparRastrosDe(login, comunidadesRemovidas);
        }
    }

    private void destruirCredenciais(String login) {
        db.getUsuarios().remove(login);
        db.getSessoes().values().removeIf(l -> l.equals(login));
    }
}