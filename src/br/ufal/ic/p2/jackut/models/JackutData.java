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

    // --- MÉTODOS DE COLEÇÃO EXPOSTOS POR LIMITAÇÃO TÉCNICA ---

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Evite expor diretamente em classes de negocio. */
    @Deprecated
    public Map<String, Usuario> getUsuarios() { return usuarios; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Evite expor diretamente em classes de negocio. */
    @Deprecated
    public void setUsuarios(Map<String, Usuario> usuarios) { this.usuarios = usuarios; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Evite expor diretamente em classes de negocio. */
    @Deprecated
    public Map<String, String> getSessoes() { return sessoes; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Evite expor diretamente em classes de negocio. */
    @Deprecated
    public void setSessoes(Map<String, String> sessoes) { this.sessoes = sessoes; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Evite expor diretamente em classes de negocio. */
    @Deprecated
    public Map<String, Comunidade> getComunidades() { return comunidades; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Evite expor diretamente em classes de negocio. */
    @Deprecated
    public void setComunidades(Map<String, Comunidade> comunidades) { this.comunidades = comunidades; }
}