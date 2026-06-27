package br.ufal.ic.p2.jackut.models;

import br.ufal.ic.p2.jackut.exceptions.ComunidadeInvalidaException;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma Comunidade na rede Jackut.
 * Herda de MembroRede para aproveitar a estrutura de perfil e atributos dinamicos.
 */
public class Comunidade extends MembroRede {
    private String descricao;
    private String dono;
    private List<String> membros;

    /**
     * Construtor vazio obrigatorio para a API JavaBeans (XMLEncoder).
     */
    public Comunidade() {
        super();
        this.membros = new ArrayList<>();
    }

    /**
     * Cria uma nova comunidade ja definindo o seu dono.
     * @param nome O nome unico da comunidade.
     * @param descricao A descricao da comunidade.
     * @param dono O login do usuario criador.
     */
    public Comunidade(String nome, String descricao, String dono) {
        super();
        this.nome = nome;
        this.descricao = descricao;
        this.dono = dono;
        this.membros = new ArrayList<>();
        this.membros.add(dono);
    }

    /**
     * Valida e adiciona um novo membro a comunidade.
     * @param login O login do usuario a ser adicionado.
     * @throws ComunidadeInvalidaException Se o usuario ja for membro.
     */
    public void registrarMembro(String login) throws ComunidadeInvalidaException {
        if (membros.contains(login)) {
            throw new ComunidadeInvalidaException("Usuario já faz parte dessa comunidade.");
        }
        membros.add(login);
    }

    /**
     * Formata os membros da comunidade para o padrao de chaves do EasyAccept.
     * @return String contendo os membros. Ex: "{user1,user2}"
     */
    public String formatarMembros() {
        return "{" + String.join(",", membros) + "}";
    }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getDono() { return dono; }
    public void setDono(String dono) { this.dono = dono; }

    // MÉTODOS DE COLEÇÃO EXPOSTOS POR LIMITAÇÃO TÉCNICA

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public List<String> getMembros() { return membros; }

    /** @deprecated USO EXCLUSIVO DA PERSISTENCIA XML. Nao utilize na logica de negocio. */
    @Deprecated
    public void setMembros(List<String> membros) { this.membros = membros; }
}