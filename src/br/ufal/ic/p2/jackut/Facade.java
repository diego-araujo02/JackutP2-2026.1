package br.ufal.ic.p2.jackut;

import br.ufal.ic.p2.jackut.services.UsuarioManager;
import br.ufal.ic.p2.jackut.exceptions.JackutException;
import br.ufal.ic.p2.jackut.utils.PersistenciaXML;

/**
 * Classe de Fachada (Facade) do sistema Jackut.
 * Centraliza as operacoes principais e isola a logica de negocio da interface.
 */
public class Facade {
    private UsuarioManager usuarioManager;

    /**
     * Construtor da classe Facade.
     * Tenta inicializar o sistema carregando os dados salvos no arquivo XML.
     * Caso nao exista arquivo previo, inicializa um gerenciador limpo.
     */
    public Facade() {
        UsuarioManager um = (UsuarioManager) PersistenciaXML.carregar("data/usuarios.xml");
        if (um != null) {
            this.usuarioManager = um;
        } else {
            this.usuarioManager = new UsuarioManager();
        }
    }

    /**
     * Limpa todas as informacoes armazenadas na memoria do sistema.
     */
    public void zerarSistema() {
        usuarioManager.zerarSistema();
    }

    /**
     * Salva o estado atual do sistema no arquivo XML de persistencia.
     */
    public void encerrarSistema() {
        PersistenciaXML.salvar(usuarioManager, "data/usuarios.xml");
    }

    /**
     * Cria uma nova conta de usuario no sistema.
     * * @param login O identificador unico do usuario.
     * @param senha A senha de acesso da conta.
     * @param nome O nome de exibicao do usuario.
     * @throws JackutException Se os dados forem invalidos ou o login ja estiver em uso.
     */
    public void criarUsuario(String login, String senha, String nome) throws JackutException {
        usuarioManager.criarUsuario(login, senha, nome);
    }

    /**
     * Autentica um usuario no sistema e cria uma sessao.
     * * @param login O login do usuario.
     * @param senha A senha do usuario.
     * @return Uma string representando o ID unico da sessao aberta.
     * @throws JackutException Se as credenciais estiverem incorretas.
     */
    public String abrirSessao(String login, String senha) throws JackutException {
        return usuarioManager.abrirSessao(login, senha);
    }

    /**
     * Recupera um atributo especifico do perfil de um usuario.
     * * @param login O identificador do usuario.
     * @param atributo O nome do atributo que se deseja consultar.
     * @return O valor armazenado no atributo.
     * @throws JackutException Se o usuario nao existir ou o atributo nao estiver preenchido.
     */
    public String getAtributoUsuario(String login, String atributo) throws JackutException {
        return usuarioManager.getAtributoUsuario(login, atributo);
    }

    /**
     * Altera ou adiciona um atributo ao perfil do usuario logado.
     * * @param idSessao O ID da sessao ativa do usuario.
     * @param atributo O atributo a ser editado.
     * @param valor O novo valor para o atributo.
     * @throws JackutException Se a sessao for invalida.
     */
    public void editarPerfil(String idSessao, String atributo, String valor) throws JackutException {
        usuarioManager.editarPerfil(idSessao, atributo, valor);
    }

    /**
     * Envia um convite de amizade ou aceita um convite pendente.
     * * @param idSessao O ID da sessao ativa do remetente.
     * @param amigo O login do usuario alvo.
     * @throws JackutException Se a operacao for invalida (ex: convidar a si mesmo).
     */
    public void adicionarAmigo(String idSessao, String amigo) throws JackutException {
        usuarioManager.adicionarAmigo(idSessao, amigo);
    }

    /**
     * Verifica se dois usuarios sao amigos confirmados no sistema.
     * * @param login O login do primeiro usuario.
     * @param amigo O login do segundo usuario.
     * @return true se forem amigos, false caso contrario.
     */
    public boolean ehAmigo(String login, String amigo) {
        return usuarioManager.ehAmigo(login, amigo);
    }

    /**
     * Recupera a lista de amigos de um usuario.
     * * @param login O login do usuario consultado.
     * @return Uma string formatada contendo os logins dos amigos.
     * @throws JackutException Se o usuario nao for encontrado.
     */
    public String getAmigos(String login) throws JackutException {
        return usuarioManager.getAmigos(login);
    }

    /**
     * Envia um recado direto para a fila de outro usuario.
     * * @param idSessao O ID da sessao ativa do remetente.
     * @param destinatario O login do usuario que recebera o recado.
     * @param recado O conteudo da mensagem.
     * @throws JackutException Se tentar enviar para si mesmo ou se o destinatario for invalido.
     */
    public void enviarRecado(String idSessao, String destinatario, String recado) throws JackutException {
        usuarioManager.enviarRecado(idSessao, destinatario, recado);
    }

    /**
     * Le e remove o recado mais antigo da fila do usuario logado.
     * * @param idSessao O ID da sessao ativa do usuario.
     * @return O conteudo do recado.
     * @throws JackutException Se a fila de recados estiver vazia.
     */
    public String lerRecado(String idSessao) throws JackutException {
        return usuarioManager.lerRecado(idSessao);
    }
}