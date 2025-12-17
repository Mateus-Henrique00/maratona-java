package ProgramacaoLogicaJavaMaratona.Polimorfismo.Test;

import ProgramacaoLogicaJavaMaratona.Polimorfismo.Computador;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Moto;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Serviço.CalculadoraTest;

public class Test1 {
    public static void main(String[] args) {
        Computador computador = new Computador("Sansung Book", 3000);
        Moto moto = new Moto("Susuki", 60000);
        CalculadoraTest.calcularImpostos(moto);
        System.out.println("--------------------------");
        CalculadoraTest.calcularImpostos(computador);
    }
}
