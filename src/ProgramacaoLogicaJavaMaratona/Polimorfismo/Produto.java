package ProgramacaoLogicaJavaMaratona.Polimorfismo;

public abstract class Produto implements Taxação{
    protected String nome;
    protected double preço;

    public Produto(String nome, double preço) {
        this.nome = nome;
        this.preço = preço;
    }


    public String getNome() {
        return nome;
    }

    public double getPreço() {
        return preço;
    }
}
