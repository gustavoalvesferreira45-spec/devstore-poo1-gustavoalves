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
    }public void ordenarPorPreco() {

    for(int i = 0; i < quantidade - 1; i++) {

        for(int j = 0; j < quantidade - 1 - i; j++) {

            if(produtos[j].getPreco() >
               produtos[j + 1].getPreco()) {

                Produto aux = produtos[j];

                produtos[j] = produtos[j + 1];

                produtos[j + 1] = aux;
            }
        }
    }
}

public void ordenarPorNome() {

    for(int i = 0; i < quantidade - 1; i++) {

        int menor = i;

        for(int j = i + 1; j < quantidade; j++) {

            if(produtos[j].getNome().compareTo(
                produtos[menor].getNome()) < 0) {

                menor = j;
            }
        }

        Produto aux = produtos[i];

        produtos[i] = produtos[menor];

        produtos[menor] = aux;
    }
}
}
