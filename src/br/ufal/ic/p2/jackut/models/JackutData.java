package br.ufal.ic.p2.jackut.models;

import java.util.HashMap;
import java.util.Map;

public class JackutData {
    private Map<String, Usuario> usuarios;
    private Map<String, String> sessoes;
    private Map<String, Comunidade> comunidades;

    public JackutData() {
        this.usuarios = new HashMap<>();
        this.sessoes = new HashMap<>();
        this.comunidades = new HashMap<>();
    }

    public void limparDados() {
        this.usuarios.clear();
        this.sessoes.clear();
        this.comunidades.clear();
    }

    public Map<String, Usuario> getUsuarios() { return usuarios; }
    public void setUsuarios(Map<String, Usuario> usuarios) { this.usuarios = usuarios; }
    public Map<String, String> getSessoes() { return sessoes; }
    public void setSessoes(Map<String, String> sessoes) { this.sessoes = sessoes; }
    public Map<String, Comunidade> getComunidades() { return comunidades; }
    public void setComunidades(Map<String, Comunidade> comunidades) { this.comunidades = comunidades; }
}
