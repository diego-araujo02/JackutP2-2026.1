package br.ufal.ic.p2.jackut.models;

import br.ufal.ic.p2.jackut.exceptions.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Representa uma entidade de Usuario na rede Jackut.
 * Centraliza os dados de perfil e gerencia as proprias regras de amizade e recados
 * (Padrão Information Expert).
 */
public class Usuario {
    private String login;
    private String senha;
    private String nome;
    private Map<String, String> perfil;
    private List<String> amigos;
    private List<String> convitesEnviados;
    private List<String> recados;

    /**
     * Construtor vazio obrigatorio para a desserializacao da API JavaBeans (XML).
     */
    public Usuario() {
        this.perfil = new HashMap<>();
        this.amigos = new ArrayList<>();
        this.convitesEnviados = new ArrayList<>();
        this.recados = new ArrayList<>();
    }

    /**
     * Construtor principal para criacao de um novo usuario.
     * @param login O identificador unico do usuario.
     * @param senha A senha de acesso.
     * @param nome O nome de exibicao.
     */
    public Usuario(String login, String senha, String nome) {
        this.login = login;
        this.senha = senha;
        this.nome = nome;
        this.perfil = new HashMap<>();
        this.amigos = new ArrayList<>();
        this.convitesEnviados = new ArrayList<>();
        this.recados = new ArrayList<>();
    }

    /**
     * Recupera um atributo especifico do usuario (base ou do perfil dinamico).
     * @param atributo O nome do atributo.
     * @return O valor do atributo correspondente.
     * @throws AtributoNaoPreenchidoException Se o atributo nao existir no perfil.
     */
    public String getAtributo(String atributo) throws AtributoNaoPreenchidoException {
        if (atributo.equals("nome")) return this.nome;
        if (atributo.equals("login")) return this.login;
        if (atributo.equals("senha")) return this.senha;

        if (perfil.containsKey(atributo)) {
            return perfil.get(atributo);
        }
        throw new AtributoNaoPreenchidoException("Atributo não preenchido.");
    }

    /**
     * Adiciona ou atualiza um atributo no mapa de perfil do usuario.
     * @param atributo O nome da caracteristica (ex: fumo, bebo, estilo).
     * @param valor O valor da caracteristica.
     */
    public void editarPerfil(String atributo, String valor) {
        this.perfil.put(atributo, valor);
    }

    /**
     * Processa a logica de envio ou aceitacao de convites de amizade.
     * Se o alvo ja enviou um convite, a amizade eh mutua e confirmada.
     * @param amigo O objeto Usuario alvo do convite.
     * @throws AmizadeInvalidaException Se violar regras (auto-convite, ja ser amigo).
     */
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

        // Verifica se existe um convite pendente vindo da outra parte
        if (amigo.getConvitesEnviados().contains(this.login)) {
            amigo.getConvitesEnviados().remove(this.login);
            this.amigos.add(amigo.getLogin());
            amigo.getAmigos().add(this.login);
        } else {
            this.convitesEnviados.add(amigo.getLogin());
        }
    }

    /**
     * Adiciona uma nova mensagem na fila de recados do usuario.
     * @param recado O texto da mensagem recebida.
     */
    public void receberRecado(String recado) {
        this.recados.add(recado);
    }

    /**
     * Le e remove a mensagem mais antiga (primeira da fila) dos recados.
     * @return O conteudo da mensagem.
     * @throws RecadoInvalidoException Se nao houver mensagens na fila.
     */
    public String lerPrimeiroRecado() throws RecadoInvalidoException {
        if (this.recados.isEmpty()) {
            throw new RecadoInvalidoException("Não há recados.");
        }
        return this.recados.remove(0);
    }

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