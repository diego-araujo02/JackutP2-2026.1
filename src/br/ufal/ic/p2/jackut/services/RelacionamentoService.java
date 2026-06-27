package br.ufal.ic.p2.jackut.services;

import br.ufal.ic.p2.jackut.exceptions.*;
import br.ufal.ic.p2.jackut.models.Usuario;

public class RelacionamentoService {
    private ContaService contaService;

    public RelacionamentoService(ContaService contaService) {
        this.contaService = contaService;
    }

    private void verificarInimigo(Usuario eu, Usuario alvo) throws RelacionamentoInvalidoException {
        if (alvo.getInimigos().contains(eu.getLogin())) {
            throw new RelacionamentoInvalidoException("Função inválida: " + alvo.getNome() + " é seu inimigo.");
        }
    }

    public void adicionarAmigo(String sessionId, String amigoLogin) throws JackutException {
        Usuario eu = contaService.buscarUsuarioLogado(sessionId);
        Usuario amigo = contaService.buscarUsuario(amigoLogin);

        verificarInimigo(eu, amigo);

        if (eu.getLogin().equals(amigo.getLogin())) throw new AmizadeInvalidaException("Usuário não pode adicionar a si mesmo como amigo.");
        if (eu.possuiAmigo(amigo.getLogin())) throw new AmizadeInvalidaException("Usuário já está adicionado como amigo.");
        if (eu.possuiConviteDe(amigo.getLogin())) throw new AmizadeInvalidaException("Usuário já está adicionado como amigo, esperando aceitação do convite.");

        if (amigo.possuiConviteDe(eu.getLogin())) {
            eu.confirmarAmizade(amigo.getLogin());
            amigo.confirmarAmizade(eu.getLogin());
        } else {
            eu.registrarConvite(amigo.getLogin());
        }
    }

    public boolean ehAmigo(String login, String amigoLogin) {
        try {
            return contaService.buscarUsuario(login).possuiAmigo(amigoLogin);
        } catch (UsuarioNaoEncontradoException e) {
            return false;
        }
    }

    public String getAmigos(String login) throws JackutException {
        return contaService.buscarUsuario(login).formatarAmigos();
    }

    public void adicionarIdolo(String idSessao, String idoloLogin) throws JackutException {
        Usuario eu = contaService.buscarUsuarioLogado(idSessao);
        Usuario idolo = contaService.buscarUsuario(idoloLogin);

        verificarInimigo(eu, idolo);

        if (eu.getLogin().equals(idolo.getLogin())) throw new RelacionamentoInvalidoException("Usuário não pode ser fã de si mesmo.");
        if (eu.getIdolos().contains(idolo.getLogin())) throw new RelacionamentoInvalidoException("Usuário já está adicionado como ídolo.");

        eu.getIdolos().add(idolo.getLogin());
        idolo.getFas().add(eu.getLogin());
    }

    public boolean ehFa(String faLogin, String idoloLogin) {
        try {
            return contaService.buscarUsuario(faLogin).getIdolos().contains(idoloLogin);
        } catch (UsuarioNaoEncontradoException e) {
            return false;
        }
    }

    public String getFas(String login) throws JackutException {
        return contaService.buscarUsuario(login).formatarFas();
    }

    public void adicionarPaquera(String idSessao, String paqueraLogin) throws JackutException {
        Usuario eu = contaService.buscarUsuarioLogado(idSessao);
        Usuario paquera = contaService.buscarUsuario(paqueraLogin);

        verificarInimigo(eu, paquera);

        if (eu.getLogin().equals(paquera.getLogin())) throw new RelacionamentoInvalidoException("Usuário não pode ser paquera de si mesmo.");
        if (eu.getPaqueras().contains(paquera.getLogin())) throw new RelacionamentoInvalidoException("Usuário já está adicionado como paquera.");

        eu.getPaqueras().add(paquera.getLogin());

        if (paquera.getPaqueras().contains(eu.getLogin())) {
            eu.receberRecado("Sistema", paquera.getNome() + " é seu paquera - Recado do Jackut.");
            paquera.receberRecado("Sistema", eu.getNome() + " é seu paquera - Recado do Jackut.");
        }
    }

    public boolean ehPaquera(String idSessao, String paqueraLogin) {
        try {
            return contaService.buscarUsuarioLogado(idSessao).getPaqueras().contains(paqueraLogin);
        } catch (JackutException e) {
            return false;
        }
    }

    public String getPaqueras(String idSessao) throws JackutException {
        return contaService.buscarUsuarioLogado(idSessao).formatarPaqueras();
    }

    public void adicionarInimigo(String idSessao, String inimigoLogin) throws JackutException {
        Usuario eu = contaService.buscarUsuarioLogado(idSessao);
        Usuario inimigo = contaService.buscarUsuario(inimigoLogin);

        if (eu.getLogin().equals(inimigo.getLogin())) throw new RelacionamentoInvalidoException("Usuário não pode ser inimigo de si mesmo.");
        if (eu.getInimigos().contains(inimigo.getLogin())) throw new RelacionamentoInvalidoException("Usuário já está adicionado como inimigo.");

        eu.getInimigos().add(inimigo.getLogin());
    }
}