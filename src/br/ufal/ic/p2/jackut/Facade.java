package br.ufal.ic.p2.jackut;

import br.ufal.ic.p2.jackut.services.UsuarioManager;
import br.ufal.ic.p2.jackut.exceptions.JackutException;
import br.ufal.ic.p2.jackut.utils.PersistenciaXML;

public class Facade {
    private UsuarioManager usuarioManager;

    public Facade() {
        UsuarioManager um = (UsuarioManager) PersistenciaXML.carregar("data/usuarios.xml");
        if (um != null) {
            this.usuarioManager = um;
        } else {
            this.usuarioManager = new UsuarioManager();
        }
    }

    public void zerarSistema() {
        usuarioManager.zerarSistema();
    }

    public void encerrarSistema() {
        PersistenciaXML.salvar(usuarioManager, "data/usuarios.xml");
    }

    public void criarUsuario(String login, String senha, String nome) throws JackutException {
        usuarioManager.criarUsuario(login, senha, nome);
    }

    public String abrirSessao(String login, String senha) throws JackutException {
        return usuarioManager.abrirSessao(login, senha);
    }

    public String getAtributoUsuario(String login, String atributo) throws JackutException {
        return usuarioManager.getAtributoUsuario(login, atributo);
    }

    public void editarPerfil(String idSessao, String atributo, String valor) throws JackutException {
        usuarioManager.editarPerfil(idSessao, atributo, valor);
    }

    public void adicionarAmigo(String idSessao, String amigo) throws JackutException {
        usuarioManager.adicionarAmigo(idSessao, amigo);
    }

    public boolean ehAmigo(String login, String amigo) {
        return usuarioManager.ehAmigo(login, amigo);
    }

    public String getAmigos(String login) throws JackutException {
        return usuarioManager.getAmigos(login);
    }

    public void enviarRecado(String idSessao, String destinatario, String recado) throws JackutException {
        usuarioManager.enviarRecado(idSessao, destinatario, recado);
    }

    public String lerRecado(String idSessao) throws JackutException {
        return usuarioManager.lerRecado(idSessao);
    }
}