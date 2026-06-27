package br.ufal.ic.p2.jackut;

import br.ufal.ic.p2.jackut.exceptions.JackutException;
import br.ufal.ic.p2.jackut.models.JackutData;
import br.ufal.ic.p2.jackut.services.*;
import br.ufal.ic.p2.jackut.utils.PersistenciaXML;

public class Facade {
    private JackutData db;
    private ContaService contaService;
    private RelacionamentoService relacionamentoService;
    private MensageriaService mensageriaService;
    private ComunidadeService comunidadeService;

    public Facade() {
        JackutData carregado = (JackutData) PersistenciaXML.carregar("data/sistema.xml");
        this.db = (carregado != null) ? carregado : new JackutData();

        this.contaService = new ContaService(this.db);
        this.relacionamentoService = new RelacionamentoService(this.contaService);
        this.mensageriaService = new MensageriaService(this.db, this.contaService);
        this.comunidadeService = new ComunidadeService(this.db, this.contaService);
    }

    public void zerarSistema() { db.limparDados(); }
    public void encerrarSistema() { PersistenciaXML.salvar(db, "data/sistema.xml"); }

    public void criarUsuario(String login, String senha, String nome) throws JackutException {
        contaService.criarUsuario(login, senha, nome);
    }
    public String abrirSessao(String login, String senha) throws JackutException {
        return contaService.abrirSessao(login, senha);
    }
    public String getAtributoUsuario(String login, String atributo) throws JackutException {
        return contaService.getAtributo(login, atributo);
    }
    public void editarPerfil(String idSessao, String atributo, String valor) throws JackutException {
        contaService.editarPerfil(idSessao, atributo, valor);
    }

    public void adicionarAmigo(String idSessao, String amigo) throws JackutException {
        relacionamentoService.adicionarAmigo(idSessao, amigo);
    }
    public boolean ehAmigo(String login, String amigo) {
        return relacionamentoService.ehAmigo(login, amigo);
    }
    public String getAmigos(String login) throws JackutException {
        return relacionamentoService.getAmigos(login);
    }

    public void enviarRecado(String idSessao, String destinatario, String recado) throws JackutException {
        mensageriaService.enviarRecado(idSessao, destinatario, recado);
    }
    public String lerRecado(String idSessao) throws JackutException {
        return mensageriaService.lerRecado(idSessao);
    }

    public void criarComunidade(String idSessao, String nome, String descricao) throws JackutException {
        comunidadeService.criarComunidade(idSessao, nome, descricao);
    }
    public String getDescricaoComunidade(String nome) throws JackutException {
        return comunidadeService.getDescricaoComunidade(nome);
    }
    public String getDonoComunidade(String nome) throws JackutException {
        return comunidadeService.getDonoComunidade(nome);
    }
    public String getMembrosComunidade(String nome) throws JackutException {
        return comunidadeService.getMembrosComunidade(nome);
    }
    public void adicionarComunidade(String idSessao, String comunidade) throws JackutException {
        comunidadeService.adicionarComunidade(idSessao, comunidade);
    }
    public String getComunidades(String login) throws JackutException {
        return comunidadeService.getComunidades(login);
    }

    public void enviarMensagem(String idSessao, String comunidade, String mensagem) throws JackutException {
        mensageriaService.enviarMensagem(idSessao, comunidade, mensagem);
    }
    public String lerMensagem(String idSessao) throws JackutException {
        return mensageriaService.lerMensagem(idSessao);
    }

    public void adicionarIdolo(String idSessao, String idolo) throws JackutException {
        relacionamentoService.adicionarIdolo(idSessao, idolo);
    }
    public boolean ehFa(String login, String idolo) {
        return relacionamentoService.ehFa(login, idolo);
    }
    public String getFas(String login) throws JackutException {
        return relacionamentoService.getFas(login);
    }

    public void adicionarPaquera(String idSessao, String paquera) throws JackutException {
        relacionamentoService.adicionarPaquera(idSessao, paquera);
    }
    public boolean ehPaquera(String idSessao, String paquera) {
        return relacionamentoService.ehPaquera(idSessao, paquera);
    }
    public String getPaqueras(String idSessao) throws JackutException {
        return relacionamentoService.getPaqueras(idSessao);
    }

    public void adicionarInimigo(String idSessao, String inimigo) throws JackutException {
        relacionamentoService.adicionarInimigo(idSessao, inimigo);
    }

    public void removerUsuario(String idSessao) throws JackutException {
        contaService.removerUsuario(idSessao);
    }
}