package br.ufal.ic.p2.jackut.models;

import br.ufal.ic.p2.jackut.exceptions.ComunidadeInvalidaException;
import java.util.ArrayList;
import java.util.List;

public class Comunidade extends MembroRede {
    private String descricao;
    private String dono;
    private List<String> membros;


    public Comunidade() {
        super();
        this.membros = new ArrayList<>();
    }

    public Comunidade(String nome, String descricao, String dono) {
        super();
        this.nome = nome;
        this.descricao = descricao;
        this.dono = dono;
        this.membros = new ArrayList<>();
        this.membros.add(dono);
    }

    public void registrarMembro(String login) throws ComunidadeInvalidaException {
        if (membros.contains(login)) {
            throw new ComunidadeInvalidaException("Usuario já faz parte dessa comunidade.");
        }
        membros.add(login);
    }

    public String formatarMembros() {
        return "{" + String.join(",", membros) + "}";
    }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getDono() { return dono; }
    public void setDono(String dono) { this.dono = dono; }
    public List<String> getMembros() { return membros; }
    public void setMembros(List<String> membros) { this.membros = membros; }
}