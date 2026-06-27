package br.ufal.ic.p2.jackut.services;

import br.ufal.ic.p2.jackut.exceptions.*;
import br.ufal.ic.p2.jackut.models.Comunidade;
import br.ufal.ic.p2.jackut.models.JackutData;
import br.ufal.ic.p2.jackut.models.Usuario;

public class MensageriaService {
    private JackutData db;
    private ContaService contaService;

    public MensageriaService(JackutData db, ContaService contaService) {
        this.db = db;
        this.contaService = contaService;
    }

    public void enviarRecado(String sessionId, String destinatarioLogin, String recado) throws JackutException {
        Usuario eu = contaService.buscarUsuarioLogado(sessionId);
        Usuario dest = contaService.buscarUsuario(destinatarioLogin);

        if (eu.getLogin().equals(dest.getLogin())) {
            throw new RecadoInvalidoException("Usuário não pode enviar recado para si mesmo.");
        }

        if (dest.getInimigos().contains(eu.getLogin())) {
            throw new RelacionamentoInvalidoException("Função inválida: " + dest.getNome() + " é seu inimigo.");
        }

        dest.receberRecado(eu.getLogin(), recado);
    }

    public String lerRecado(String sessionId) throws JackutException {
        return contaService.buscarUsuarioLogado(sessionId).lerPrimeiroRecado();
    }

    public void enviarMensagem(String idSessao, String comunidadeNome, String mensagem) throws JackutException {
        Usuario eu = contaService.buscarUsuarioLogado(idSessao);

        if (!db.getComunidades().containsKey(comunidadeNome)) {
            throw new ComunidadeNaoEncontradaException("Comunidade não existe.");
        }

        Comunidade comunidade = db.getComunidades().get(comunidadeNome);

        for (String membroLogin : comunidade.getMembros()) {
            Usuario membro = db.getUsuarios().get(membroLogin);
            if (membro != null) {
                membro.receberMensagem(eu.getLogin(), mensagem);
            }
        }
    }

    public String lerMensagem(String idSessao) throws JackutException {
        return contaService.buscarUsuarioLogado(idSessao).lerPrimeiraMensagem();
    }
}