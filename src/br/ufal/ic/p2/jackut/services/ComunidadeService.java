package br.ufal.ic.p2.jackut.services;

import br.ufal.ic.p2.jackut.exceptions.*;
import br.ufal.ic.p2.jackut.models.Comunidade;
import br.ufal.ic.p2.jackut.models.JackutData;
import br.ufal.ic.p2.jackut.models.Usuario;

public class ComunidadeService {
    private JackutData db;
    private ContaService contaService;

    public ComunidadeService(JackutData db, ContaService contaService) {
        this.db = db;
        this.contaService = contaService;
    }

    public void criarComunidade(String sessionId, String nome, String descricao) throws JackutException {
        Usuario logado = contaService.buscarUsuarioLogado(sessionId);

        if (db.getComunidades().containsKey(nome)) {
            throw new ComunidadeJaExisteException("Comunidade com esse nome já existe.");
        }

        Comunidade c = new Comunidade(nome, descricao, logado.getLogin());
        db.getComunidades().put(nome, c);
        logado.registrarComunidade(nome);
    }

    private Comunidade buscarComunidade(String nome) throws ComunidadeNaoEncontradaException {
        if (!db.getComunidades().containsKey(nome)) {
            throw new ComunidadeNaoEncontradaException("Comunidade não existe.");
        }
        return db.getComunidades().get(nome);
    }

    public String getDescricaoComunidade(String nome) throws JackutException {
        return buscarComunidade(nome).getDescricao();
    }

    public String getDonoComunidade(String nome) throws JackutException {
        return buscarComunidade(nome).getDono();
    }

    public String getMembrosComunidade(String nome) throws JackutException {
        return buscarComunidade(nome).formatarMembros();
    }

    public void adicionarComunidade(String sessionId, String nome) throws JackutException {
        Usuario logado = contaService.buscarUsuarioLogado(sessionId);
        Comunidade c = buscarComunidade(nome);

        c.registrarMembro(logado.getLogin());
        logado.registrarComunidade(nome);
    }

    public String getComunidades(String login) throws JackutException {
        return contaService.buscarUsuario(login).formatarComunidades();
    }
}