package br.ufal.ic.p2.jackut.models;

import br.ufal.ic.p2.jackut.exceptions.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma entidade de Usuario na rede Jackut.
 * Centraliza os dados do usuario e gerencia suas proprias listas e regras de negocio
 * (Padrao Information Expert), evitando vazamento de regras para os Services.
 */
public class Usuario extends MembroRede {
    private String login;
    private String senha;
    private List<String> amigos;
    private List<String> convitesEnviados;
    private List<String> comunidades;
    private List<MensagemJackut> recados;
    private List<MensagemJackut> mensagens;
    private List<String> idolos;
    private List<String> fas;
    private List<String> paqueras;
    private List<String> inimigos;

    /**
     * Construtor vazio obrigatorio para a desserializacao da API JavaBeans (XMLEncoder).
     */
    public Usuario() {
        super();
        inicializarListas();
    }

    /**
     * Construtor principal para criacao de um novo usuario.
     * @param login O identificador unico do usuario.
     * @param senha A senha de acesso.
     * @param nome O nome de exibicao.
     */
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
        this.recados.add(new MensagemJackut(remetenteLogin, recado));
    }

    public String lerPrimeiroRecado() throws RecadoInvalidoException {
        if (this.recados.isEmpty()) throw new RecadoInvalidoException("Não há recados.");
        return this.recados.remove(0).getTexto();
    }

    public void receberMensagem(String remetenteLogin, String mensagem) {
        this.mensagens.add(new MensagemJackut(remetenteLogin, mensagem));
    }

    public String lerPrimeiraMensagem() throws MensagemInvalidaException {
        if (this.mensagens.isEmpty()) throw new MensagemInvalidaException("Não há mensagens.");
        return this.mensagens.remove(0).getTexto();
    }

    /**
     * Limpa de forma autonoma todos os rastros de um usuario removido da rede.
     * @param loginRemovido O login do usuario deletado.
     * @param comunidadesApagadas Lista de comunidades que deixaram de existir.
     */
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

        this.recados.removeIf(r -> r.getAutor().equals(loginRemovido));
        this.mensagens.removeIf(m -> m.getAutor().equals(loginRemovido));
    }

    public String formatarFas() { return "{" + String.join(",", fas) + "}"; }
    public String formatarPaqueras() { return "{" + String.join(",", paqueras) + "}"; }


    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    // MÉTODOS DE COLEÇÃO EXPOSTOS POR LIMITAÇÃO TÉCNICA

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<String> getAmigos() { return amigos; }
    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setAmigos(List<String> amigos) { this.amigos = amigos; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<String> getConvitesEnviados() { return convitesEnviados; }
    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setConvitesEnviados(List<String> c) { this.convitesEnviados = c; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<MensagemJackut> getRecados() { return recados; }
    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setRecados(List<MensagemJackut> recados) { this.recados = recados; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<MensagemJackut> getMensagens() { return mensagens; }
    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setMensagens(List<MensagemJackut> mensagens) { this.mensagens = mensagens; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<String> getComunidades() { return comunidades; }
    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setComunidades(List<String> c) { this.comunidades = c; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<String> getIdolos() { return idolos; }
    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setIdolos(List<String> idolos) { this.idolos = idolos; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<String> getFas() { return fas; }
    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setFas(List<String> fas) { this.fas = fas; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<String> getPaqueras() { return paqueras; }
    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setPaqueras(List<String> paqueras) { this.paqueras = paqueras; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<String> getInimigos() { return inimigos; }
    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setInimigos(List<String> inimigos) { this.inimigos = inimigos; }
}