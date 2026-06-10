package br.ufal.ic.p2.jackut.models;

import br.ufal.ic.p2.jackut.exceptions.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Usuario {
    private String login;
    private String senha;
    private String nome;
    private Map<String, String> perfil;
    private List<String> amigos;
    private List<String> convitesEnviados;
    private List<String> recados;

    public Usuario() {
        this.perfil = new HashMap<>();
        this.amigos = new ArrayList<>();
        this.convitesEnviados = new ArrayList<>();
        this.recados = new ArrayList<>();
    }

    public Usuario(String login, String senha, String nome) {
        this.login = login;
        this.senha = senha;
        this.nome = nome;
        this.perfil = new HashMap<>();
        this.amigos = new ArrayList<>();
        this.convitesEnviados = new ArrayList<>();
        this.recados = new ArrayList<>();
    }

    public String getAtributo(String atributo) throws AtributoNaoPreenchidoException {
        if (atributo.equals("nome")) return this.nome;
        if (atributo.equals("login")) return this.login;
        if (atributo.equals("senha")) return this.senha;

        if (perfil.containsKey(atributo)) {
            return perfil.get(atributo);
        }
        throw new AtributoNaoPreenchidoException("Atributo não preenchido.");
    }

    public void editarPerfil(String atributo, String valor) {
        this.perfil.put(atributo, valor);
    }

    public void convidarAmigo(Usuario amigo) throws AmizadeInvalidaException {
        if (this.login.equals(amigo.getLogin())) {
            throw new AmizadeInvalidaException("Usuário não pode adicionar a si mesmo como amigo.");
        }
        if (this.amigos.contains(amigo.getLogin())) {
            throw new AmizadeInvalidaException("Usuário já está adicionado como amigo.");
        }
        if (this.convitesEnviados.contains(amigo.getLogin())) {
            throw new AmizadeInvalidaException("Usuário já está adicionado como amigo, esperando aceitação do convite.");
        }

        if (amigo.getConvitesEnviados().contains(this.login)) {
            amigo.getConvitesEnviados().remove(this.login);
            this.amigos.add(amigo.getLogin());
            amigo.getAmigos().add(this.login);
        } else {
            this.convitesEnviados.add(amigo.getLogin());
        }
    }

    public void receberRecado(String recado) {
        this.recados.add(recado);
    }

    public String lerPrimeiroRecado() throws RecadoInvalidoException {
        if (this.recados.isEmpty()) {
            throw new RecadoInvalidoException("Não há recados.");
        }
        return this.recados.remove(0);
    }

    // Getters e Setters
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Map<String, String> getPerfil() { return perfil; }
    public void setPerfil(Map<String, String> perfil) { this.perfil = perfil; }
    public List<String> getAmigos() { return amigos; }
    public void setAmigos(List<String> amigos) { this.amigos = amigos; }
    public List<String> getConvitesEnviados() { return convitesEnviados; }
    public void setConvitesEnviados(List<String> convitesEnviados) { this.convitesEnviados = convitesEnviados; }
    public List<String> getRecados() { return recados; }
    public void setRecados(List<String> recados) { this.recados = recados; }
}