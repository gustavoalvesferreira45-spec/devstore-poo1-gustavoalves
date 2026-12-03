package model;

public class Eletronico extends Produto {

    private double taxaImportacao;

    public Eletronico(int c,
                      String n,
                      double p,
                      double taxa) {

        super(c, n, p);

        taxaImportacao = taxa;
    }

    public double calcularPrecoFinal() {

        return preco +
               (preco * taxaImportacao / 100);
    }
}
