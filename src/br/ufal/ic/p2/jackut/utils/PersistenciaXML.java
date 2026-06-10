package br.ufal.ic.p2.jackut.utils;

import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.*;

public class PersistenciaXML {
    public static void salvar(Object objeto, String caminho) {
        try {
            File arquivo = new File(caminho);
            arquivo.getParentFile().mkdirs();

            XMLEncoder encoder = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(arquivo)));
            encoder.writeObject(objeto);
            encoder.close();
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public static Object carregar(String caminho) {
        try (XMLDecoder decoder = new XMLDecoder(new BufferedInputStream(new FileInputStream(caminho)))) {
            return decoder.readObject();
        } catch (Exception e) {
            return null;
        }
    }
}