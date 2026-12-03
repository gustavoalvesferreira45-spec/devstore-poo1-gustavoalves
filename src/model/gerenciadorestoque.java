package service;

import java.util.ArrayList;
import model.Produto;

public class GerenciadorEstoque {

    private ArrayList<Produto> produtos =
            new ArrayList<Produto>();

    public void adicionarProduto(Produto p) {

        produtos.add(p);
    }

    public Produto buscarProdutoPorCodigo(int codigo) {

        for(Produto p : produtos) {

            if(p.getCodigo() == codigo) {

                return p;
            }
        }

        return null;
    }

    public void removerProduto(int codigo) {

        for(int i = 0; i < produtos.size(); i++) {

            if(produtos.get(i).getCodigo()
                    == codigo) {

                produtos.remove(i);
                break;
            }
        }
    }

    public int quantidadeProdutos() {

        return produtos.size();
    }

    public void ordenarPorPreco() {

        for(int i = 0; i < produtos.size() - 1; i++) {

            for(int j = 0;
                j < produtos.size() - 1 - i;
                j++) {

                if(produtos.get(j).getPreco() >
                   produtos.get(j + 1).getPreco()) {

                    Produto aux = produtos.get(j);

                    produtos.set(j,
                            produtos.get(j + 1));

                    produtos.set(j + 1,
                            aux);
                }
            }
        }
    }

    public void ordenarPorNome() {

        for(int i = 0;
            i < produtos.size() - 1;
            i++) {

            int menor = i;

            for(int j = i + 1;
                j < produtos.size();
                j++) {

                if(produtos.get(j)
                        .getNome()
                        .compareTo(
                          produtos.get(menor)
                          .getNome()) < 0) {

                    menor = j;
                }
            }

            Produto aux =
                    produtos.get(i);

            produtos.set(
                    i,
                    produtos.get(menor));

            produtos.set(
                    menor,
                    aux);
        }
    }
}
