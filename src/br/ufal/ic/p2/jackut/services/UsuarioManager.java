package br.ufal.ic.p2.jackut.services;

import br.ufal.ic.p2.jackut.models.Usuario;
import br.ufal.ic.p2.jackut.exceptions.*;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Gerenciador principal de usuarios e sessoes do sistema Jackut.
 * Responsavel por aplicar as regras de negocio, validacoes e coordenar as acoes
 * delegadas pela classe Facade.
 */
public class UsuarioManager {
    private Map<String, Usuario> usuarios;
    private Map<String, String> sessoes;

    /**
     * Construtor padrao.
     * Inicializa as estruturas de dados para o armazenamento em memoria.
     */
    public UsuarioManager() {
        this.usuarios = new HashMap<>();
        this.sessoes = new HashMap<>();
    }

    /**
     * Metodo auxiliar para buscar um usuario pelo login.
     * @param login O login do usuario procurado.
     * @return A instancia do Usuario correspondente.
     * @throws UsuarioNaoEncontradoException Se o usuario nao existir no sistema.
     */
    private Usuario getUsuario(String login) throws UsuarioNaoEncontradoException {
        if (!usuarios.containsKey(login)) {
            throw new UsuarioNaoEncontradoException("Usuário não cadastrado.");
        }
        return usuarios.get(login);
    }

    /**
     * Metodo auxiliar para recuperar o usuario vinculado a uma sessao ativa.
     * @param sessionId O ID da sessao ativa.
     * @return A instancia do Usuario logado.
     * @throws UsuarioNaoEncontradoException Se o ID da sessao for invalido ou nao mapear um usuario existente.
     */
    private Usuario getUsuarioLogado(String sessionId) throws UsuarioNaoEncontradoException {
        String login = sessoes.get(sessionId);
        if (login == null) throw new UsuarioNaoEncontradoException("Usuário não cadastrado.");
        return getUsuario(login);
    }

    /**
     * Valida os dados de entrada e cria um novo usuario no sistema.
     * @param login O login unico do novo usuario.
     * @param senha A senha de acesso.
     * @param nome O nome de exibicao do usuario.
     * @throws JackutException Se os campos forem nulos/vazios ou se o login ja estiver em uso.
     */
    public void criarUsuario(String login, String senha, String nome) throws JackutException {
        if (login == null || login.trim().isEmpty()) throw new UsuarioInvalidoException("Login inválido.");
        if (senha == null || senha.trim().isEmpty()) throw new UsuarioInvalidoException("Senha inválida.");
        if (usuarios.containsKey(login)) throw new UsuarioJaExisteException("Conta com esse nome já existe.");

        usuarios.put(login, new Usuario(login, senha, nome));
    }

    /**
     * Verifica as credenciais do usuario e gera um token de sessao unico.
     * @param login O login do usuario.
     * @param senha A senha para verificacao.
     * @return Uma string contendo o UUID da sessao gerada.
     * @throws LoginInvalidoException Se os dados forem vazios, o usuario nao existir ou a senha estiver incorreta.
     */
    public String abrirSessao(String login, String senha) throws LoginInvalidoException {
        if (login == null || senha == null || login.trim().isEmpty() || senha.trim().isEmpty()) {
            throw new LoginInvalidoException("Login ou senha inválidos.");
        }

        Usuario u = usuarios.get(login);
        if (u == null || !u.getSenha().equals(senha)) {
            throw new LoginInvalidoException("Login ou senha inválidos.");
        }

        String sessionId = UUID.randomUUID().toString();
        sessoes.put(sessionId, login);
        return sessionId;
    }

    /**
     * Busca o valor de um atributo especifico do perfil de um usuario.
     * @param login O login do usuario consultado.
     * @param atributo O nome do atributo.
     * @return O valor cadastrado no perfil.
     * @throws JackutException Se o usuario nao existir ou o atributo nao estiver definido.
     */
    public String getAtributoUsuario(String login, String atributo) throws JackutException {
        return getUsuario(login).getAtributo(atributo);
    }

    /**
     * Edita ou adiciona um novo atributo no perfil do usuario logado.
     * @param sessionId A sessao do usuario que deseja editar o proprio perfil.
     * @param atributo O nome do atributo.
     * @param valor O valor a ser associado.
     * @throws UsuarioNaoEncontradoException Se a sessao for invalida.
     */
    public void editarPerfil(String sessionId, String atributo, String valor) throws UsuarioNaoEncontradoException {
        getUsuarioLogado(sessionId).editarPerfil(atributo, valor);
    }

    /**
     * Dispara o envio de um convite de amizade de um usuario para outro.
     * @param sessionId A sessao do remetente do convite.
     * @param amigoLogin O login do usuario alvo.
     * @throws JackutException Se as regras de amizade forem violadas (ex: auto-adicao).
     */
    public void adicionarAmigo(String sessionId, String amigoLogin) throws JackutException {
        Usuario eu = getUsuarioLogado(sessionId);
        Usuario amigo = getUsuario(amigoLogin);
        eu.convidarAmigo(amigo);
    }

    /**
     * Confirma se existe uma relacao de amizade reciproca entre dois usuarios.
     * @param login O primeiro usuario.
     * @param amigoLogin O segundo usuario.
     * @return true se a amizade existir, false caso contrario ou se algum usuario for invalido.
     */
    public boolean ehAmigo(String login, String amigoLogin) {
        try {
            return getUsuario(login).getAmigos().contains(amigoLogin);
        } catch (UsuarioNaoEncontradoException e) {
            return false;
        }
    }

    /**
     * Retorna os amigos de um usuario no formato de conjunto {amigo1,amigo2}.
     * @param login O login do usuario dono da lista.
     * @return String contendo a lista de amigos formatada.
     * @throws UsuarioNaoEncontradoException Se o usuario nao for encontrado.
     */
    public String getAmigos(String login) throws UsuarioNaoEncontradoException {
        Usuario u = getUsuario(login);
        return "{" + String.join(",", u.getAmigos()) + "}";
    }

    /**
     * Envia um recado para a fila de mensagens de outro usuario.
     * @param sessionId A sessao do remetente.
     * @param destinatarioLogin O login do destinatario.
     * @param recado O texto do recado.
     * @throws JackutException Se a tentativa de envio for para si mesmo ou destinatario nao existir.
     */
    public void enviarRecado(String sessionId, String destinatarioLogin, String recado) throws JackutException {
        Usuario eu = getUsuarioLogado(sessionId);
        Usuario destinatario = getUsuario(destinatarioLogin);

        if (eu.getLogin().equals(destinatario.getLogin())) {
            throw new RecadoInvalidoException("Usuário não pode enviar recado para si mesmo.");
        }

        destinatario.receberRecado(recado);
    }

    /**
     * Le o proximo recado disponivel na fila do usuario e o remove da lista.
     * @param sessionId A sessao do usuario autenticado.
     * @return O conteudo do recado lido.
     * @throws JackutException Se nao houver recados pendentes.
     */
    public String lerRecado(String sessionId) throws JackutException {
        return getUsuarioLogado(sessionId).lerPrimeiroRecado();
    }

    /**
     * Esvazia completamente os mapas de usuarios e sessoes do sistema.
     */
    public void zerarSistema() {
        usuarios.clear();
        sessoes.clear();
    }

    // ==========================================================
    // GETTERS E SETTERS OBRIGATORIOS PARA A PERSISTENCIA XML
    // ==========================================================

    /**
     * Recupera o mapa de usuarios. Necessario para serializacao XML.
     * @return Mapa de usuarios.
     */
    public Map<String, Usuario> getUsuarios() { return usuarios; }

    /**
     * Define o mapa de usuarios. Necessario para desserializacao XML.
     * @param usuarios Mapa contendo os usuarios restaurados.
     */
    public void setUsuarios(Map<String, Usuario> usuarios) { this.usuarios = usuarios; }

    /**
     * Recupera o mapa de sessoes ativas. Necessario para serializacao XML.
     * @return Mapa de sessoes.
     */
    public Map<String, String> getSessoes() { return sessoes; }

    /**
     * Define o mapa de sessoes ativas. Necessario para desserializacao XML.
     * @param sessoes Mapa contendo as sessoes restauradas.
     */
    public void setSessoes(Map<String, String> sessoes) { this.sessoes = sessoes; }
}