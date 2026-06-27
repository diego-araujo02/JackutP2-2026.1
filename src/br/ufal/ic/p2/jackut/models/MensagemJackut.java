package br.ufal.ic.p2.jackut.models;

public class MensagemJackut {
    private String autor;
    private String texto;

    public MensagemJackut() {}

    public MensagemJackut(String autor, String texto) {
        this.autor = autor;
        this.texto = texto;
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
}