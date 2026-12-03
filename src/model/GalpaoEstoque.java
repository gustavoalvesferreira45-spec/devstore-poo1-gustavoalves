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
}
