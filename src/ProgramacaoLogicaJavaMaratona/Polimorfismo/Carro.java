package ProgramacaoLogicaJavaMaratona.Polimorfismo;

public class Carro extends Produto {
    public static final double IMPOSTO_POR_CENTO = 0.40;
    public Carro(String nome, double preço) {
        super(nome, preço);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public double calcularImposto() {
        return this.preço * IMPOSTO_POR_CENTO;
    }
}
