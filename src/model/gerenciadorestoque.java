package service;

import model.Produto;

public class GerenciadorEstoque {

    private Produto[] produtos =
            new Produto[100];

    private int quantidade = 0;

    public void adicionarProduto(Produto p) {

        produtos[quantidade] = p;
        quantidade++;
    }

    public Produto buscarProdutoPorCodigo(int codigo) {

        for(int i = 0; i < quantidade; i++) {

            if(produtos[i].getCodigo() == codigo) {
                return produtos[i];
            }
        }

        return null;
    }
}
