package model;

public abstract class Produto {

    protected int codigo;
    protected String nome;
    protected double preco;

    public Produto(int c, String n, double p) {

        codigo = c;
        nome = n;
        preco = p;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
