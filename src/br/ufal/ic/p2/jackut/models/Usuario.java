package br.ufal.ic.p2.jackut.models;

import br.ufal.ic.p2.jackut.exceptions.*;
import java.util.ArrayList;
import java.util.List;

public class Usuario extends MembroRede {
    private String login;
    private String senha;
    private List<String> amigos;
    private List<String> convitesEnviados;
    private List<String> recados;
    private List<String> comunidades;

    private List<String> mensagens;
    private List<String> idolos;
    private List<String> fas;
    private List<String> paqueras;
    private List<String> inimigos;

    public Usuario() {
        super();
        inicializarListas();
    }

    public Usuario(String login, String senha, String nome) {
        super();
        this.login = login;
        this.senha = senha;
        this.nome = nome;
        inicializarListas();
    }

    private void inicializarListas() {
        this.amigos = new ArrayList<>();
        this.convitesEnviados = new ArrayList<>();
        this.recados = new ArrayList<>();
        this.comunidades = new ArrayList<>();
        this.mensagens = new ArrayList<>();
        this.idolos = new ArrayList<>();
        this.fas = new ArrayList<>();
        this.paqueras = new ArrayList<>();
        this.inimigos = new ArrayList<>();
    }

    @Override
    public String getAtributo(String atributo) throws AtributoNaoPreenchidoException {
        if (atributo.equals("login")) return this.login;
        if (atributo.equals("senha")) return this.senha;
        return super.getAtributo(atributo);
    }

    public boolean possuiAmigo(String amigoLogin) { return this.amigos.contains(amigoLogin); }
    public boolean possuiConviteDe(String amigoLogin) { return this.convitesEnviados.contains(amigoLogin); }
    public void confirmarAmizade(String amigoLogin) {
        this.convitesEnviados.remove(amigoLogin);
        this.amigos.add(amigoLogin);
    }
    public void registrarConvite(String amigoLogin) { this.convitesEnviados.add(amigoLogin); }
    public String formatarAmigos() { return "{" + String.join(",", this.amigos) + "}"; }

    public void registrarComunidade(String nomeComunidade) { this.comunidades.add(nomeComunidade); }
    public String formatarComunidades() { return "{" + String.join(",", this.comunidades) + "}"; }

    public void receberRecado(String remetenteLogin, String recado) {
        this.recados.add(remetenteLogin + "|||" + recado);
    }

    public String lerPrimeiroRecado() throws RecadoInvalidoException {
        if (this.recados.isEmpty()) throw new RecadoInvalidoException("Não há recados.");
        String raw = this.recados.remove(0);
        return raw.contains("|||") ? raw.substring(raw.indexOf("|||") + 3) : raw;
    }

    public void receberMensagem(String remetenteLogin, String mensagem) {
        this.mensagens.add(remetenteLogin + "|||" + mensagem);
    }

    public String lerPrimeiraMensagem() throws MensagemInvalidaException {
        if (this.mensagens.isEmpty()) throw new MensagemInvalidaException("Não há mensagens.");
        String raw = this.mensagens.remove(0);
        return raw.contains("|||") ? raw.substring(raw.indexOf("|||") + 3) : raw;
    }

    public void limparRastrosDe(String loginRemovido, java.util.List<String> comunidadesApagadas) {
        this.amigos.remove(loginRemovido);
        this.convitesEnviados.remove(loginRemovido);
        this.idolos.remove(loginRemovido);
        this.fas.remove(loginRemovido);
        this.paqueras.remove(loginRemovido);
        this.inimigos.remove(loginRemovido);

        if (comunidadesApagadas != null && !comunidadesApagadas.isEmpty()) {
            this.comunidades.removeAll(comunidadesApagadas);
        }

        this.recados.removeIf(r -> r.startsWith(loginRemovido + "|||"));
        this.mensagens.removeIf(m -> m.startsWith(loginRemovido + "|||"));
    }

    public String formatarFas() { return "{" + String.join(",", fas) + "}"; }
    public String formatarPaqueras() { return "{" + String.join(",", paqueras) + "}"; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public List<String> getAmigos() { return amigos; }
    public void setAmigos(List<String> amigos) { this.amigos = amigos; }
    public List<String> getConvitesEnviados() { return convitesEnviados; }
    public void setConvitesEnviados(List<String> c) { this.convitesEnviados = c; }
    public List<String> getRecados() { return recados; }
    public void setRecados(List<String> recados) { this.recados = recados; }
    public List<String> getComunidades() { return comunidades; }
    public void setComunidades(List<String> c) { this.comunidades = c; }
    public List<String> getMensagens() { return mensagens; }
    public void setMensagens(List<String> mensagens) { this.mensagens = mensagens; }
    public List<String> getIdolos() { return idolos; }
    public void setIdolos(List<String> idolos) { this.idolos = idolos; }
    public List<String> getFas() { return fas; }
    public void setFas(List<String> fas) { this.fas = fas; }
    public List<String> getPaqueras() { return paqueras; }
    public void setPaqueras(List<String> paqueras) { this.paqueras = paqueras; }
    public List<String> getInimigos() { return inimigos; }
    public void setInimigos(List<String> inimigos) { this.inimigos = inimigos; }
}