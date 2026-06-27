package br.ufal.ic.p2.jackut.models;

import br.ufal.ic.p2.jackut.exceptions.AtributoNaoPreenchidoException;
import java.util.HashMap;
import java.util.Map;

public abstract class MembroRede {
    protected String nome;
    protected Map<String, String> perfil;

    public MembroRede() {
        this.perfil = new HashMap<>();
    }

    public String getAtributo(String atributo) throws AtributoNaoPreenchidoException {
        if (atributo.equals("nome")) return this.nome;

        if (perfil.containsKey(atributo)) {
            return perfil.get(atributo);
        }
        throw new AtributoNaoPreenchidoException("Atributo não preenchido.");
    }

    public void editarPerfil(String atributo, String valor) {
        this.perfil.put(atributo, valor);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Map<String, String> getPerfil() { return perfil; }
    public void setPerfil(Map<String, String> perfil) { this.perfil = perfil; }
}