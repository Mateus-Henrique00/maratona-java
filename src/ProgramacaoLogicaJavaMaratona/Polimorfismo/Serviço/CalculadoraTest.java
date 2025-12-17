package ProgramacaoLogicaJavaMaratona.Polimorfismo.Serviço;

import ProgramacaoLogicaJavaMaratona.Polimorfismo.Computador;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Moto;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Produto;

public class CalculadoraTest {

    public static void calcularImpostos(Produto produto){
        double imposto = produto.calcularImposto();
        System.out.println("Relatorio do imposto");
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço: " + produto.getPreço());
        System.out.println("Valor a ser pago de Imposto " + imposto);
        if (produto instanceof Computador) {
            Computador computador = (Computador) produto;
            System.out.println(computador.getRam());
        }
    }
}
