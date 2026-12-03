package main;

import model.Vestuario;
import service.GerenciadorEstoque;

public class Main {

    public static void main(String[] args) {

        GerenciadorEstoque estoque =
                new GerenciadorEstoque();

        Vestuario camisa =
                new Vestuario(
                        1,
                        "Camisa",
                        100.0,
                        "M",
                        "Algodao",
                        10);

        estoque.adicionarProduto(camisa);

        System.out.println(
                estoque.buscarProdutoPorCodigo(1));
    }
}
