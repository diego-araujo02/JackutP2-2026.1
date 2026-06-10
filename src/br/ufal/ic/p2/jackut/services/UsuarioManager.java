package br.ufal.ic.p2.jackut.services;

import br.ufal.ic.p2.jackut.models.Usuario;
import br.ufal.ic.p2.jackut.exceptions.*;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class UsuarioManager {
    private Map<String, Usuario> usuarios;
    private Map<String, String> sessoes;

    public UsuarioManager() {
        this.usuarios = new HashMap<>();
        this.sessoes = new HashMap<>();
    }

    private Usuario getUsuario(String login) throws UsuarioNaoEncontradoException {
        if (!usuarios.containsKey(login)) {
            throw new UsuarioNaoEncontradoException("Usuário não cadastrado.");
        }
        return usuarios.get(login);
    }

    private Usuario getUsuarioLogado(String sessionId) throws UsuarioNaoEncontradoException {
        String login = sessoes.get(sessionId);
        if (login == null) throw new UsuarioNaoEncontradoException("Usuário não cadastrado.");
        return getUsuario(login);
    }

    public void criarUsuario(String login, String senha, String nome) throws JackutException {
        if (login == null || login.trim().isEmpty()) throw new UsuarioInvalidoException("Login inválido.");
        if (senha == null || senha.trim().isEmpty()) throw new UsuarioInvalidoException("Senha inválida.");
        if (usuarios.containsKey(login)) throw new UsuarioJaExisteException("Conta com esse nome já existe.");

        usuarios.put(login, new Usuario(login, senha, nome));
    }

    public String abrirSessao(String login, String senha) throws LoginInvalidoException {
        if (login == null || senha == null || login.trim().isEmpty() || senha.trim().isEmpty()) {
            throw new LoginInvalidoException("Login ou senha inválidos.");
        }

        Usuario u = usuarios.get(login);
        if (u == null || !u.getSenha().equals(senha)) {
            throw new LoginInvalidoException("Login ou senha inválidos.");
        }

        String sessionId = UUID.randomUUID().toString();
        sessoes.put(sessionId, login);
        return sessionId;
    }

    public String getAtributoUsuario(String login, String atributo) throws JackutException {
        return getUsuario(login).getAtributo(atributo);
    }

    public void editarPerfil(String sessionId, String atributo, String valor) throws UsuarioNaoEncontradoException {
        getUsuarioLogado(sessionId).editarPerfil(atributo, valor);
    }

    public void adicionarAmigo(String sessionId, String amigoLogin) throws JackutException {
        Usuario eu = getUsuarioLogado(sessionId);
        Usuario amigo = getUsuario(amigoLogin);
        eu.convidarAmigo(amigo);
    }

    public boolean ehAmigo(String login, String amigoLogin) {
        try {
            return getUsuario(login).getAmigos().contains(amigoLogin);
        } catch (UsuarioNaoEncontradoException e) {
            return false;
        }
    }

    public String getAmigos(String login) throws UsuarioNaoEncontradoException {
        Usuario u = getUsuario(login);
        return "{" + String.join(",", u.getAmigos()) + "}";
    }

    public void enviarRecado(String sessionId, String destinatarioLogin, String recado) throws JackutException {
        Usuario eu = getUsuarioLogado(sessionId);
        Usuario destinatario = getUsuario(destinatarioLogin);

        if (eu.getLogin().equals(destinatario.getLogin())) {
            throw new RecadoInvalidoException("Usuário não pode enviar recado para si mesmo.");
        }

        destinatario.receberRecado(recado);
    }

    public String lerRecado(String sessionId) throws JackutException {
        return getUsuarioLogado(sessionId).lerPrimeiroRecado();
    }

    public void zerarSistema() {
        usuarios.clear();
        sessoes.clear();
    }

    public Map<String, Usuario> getUsuarios() { return usuarios; }
    public void setUsuarios(Map<String, Usuario> usuarios) { this.usuarios = usuarios; }
    public Map<String, String> getSessoes() { return sessoes; }
    public void setSessoes(Map<String, String> sessoes) { this.sessoes = sessoes; }
}