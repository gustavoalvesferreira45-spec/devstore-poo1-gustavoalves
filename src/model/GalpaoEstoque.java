package model;

public class GalpaoEstoque {

    private Produto[][] galpao;

    public GalpaoEstoque(int corredores,
                         int prateleiras) {

        galpao =
            new Produto[corredores][prateleiras];
    }

    public void alocarProduto(
            Produto p,
            int corredor,
            int prateleira) {

        if(galpao[corredor][prateleira] == null) {

            galpao[corredor][prateleira] = p;
        }
    }
    alocar produto
    public void exibirMapaGalpao() {

    for(int i = 0; i < galpao.length; i++) {

        System.out.println("Corredor " + i);

        for(int j = 0; j < galpao[i].length; j++) {

            if(galpao[i][j] == null) {

                System.out.print("[LIVRE] ");

            } else {

                System.out.print("[OCUPADO] ");
            }
        }

        System.out.println();
    }
}
}
