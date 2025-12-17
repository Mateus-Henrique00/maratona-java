package ProgramacaoLogicaJavaMaratona.Polimorfismo;

public class Computador extends Produto {
    private String Ram;
    public static final double IMPOSTO_POR_CENTO = 0.20;

    public Computador(String nome, double preço) {
        super(nome, preço);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando imposto sobre o produto ");
        return this.preço * IMPOSTO_POR_CENTO;
    }

    public String getRam() {
        return Ram;
    }

    public void setRam(String ram) {
        Ram = ram;
    }
}
