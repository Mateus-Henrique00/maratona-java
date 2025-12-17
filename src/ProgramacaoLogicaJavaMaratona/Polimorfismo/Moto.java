package ProgramacaoLogicaJavaMaratona.Polimorfismo;

public class Moto extends Produto{

    public static final double IMPOSTO_POR_CENTO = 0.04;

    public Moto(String nome, double preço) {
        super(nome, preço);

    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando impostos do produto ");
        return this.preço * IMPOSTO_POR_CENTO;
    }


}
