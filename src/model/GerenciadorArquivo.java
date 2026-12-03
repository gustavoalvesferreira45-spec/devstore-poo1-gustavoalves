package model;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class GerenciadorArquivo {

    public void salvarArquivo(String texto) {

        try {

            BufferedWriter bw =
                new BufferedWriter(
                new FileWriter(
                "estoque_devstore.txt"));

            bw.write(texto);

            bw.close();

        } catch(IOException e) {

            System.out.println("Erro");
        }
    }
}
