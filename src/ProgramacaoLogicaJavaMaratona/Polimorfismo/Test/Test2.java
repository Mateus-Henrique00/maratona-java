package ProgramacaoLogicaJavaMaratona.Polimorfismo.Test;

import ProgramacaoLogicaJavaMaratona.Polimorfismo.Carro;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Computador;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Moto;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Produto;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Serviço.CalculadoraTest;

public class Test2 {
    public static void main(String[] args) {

        Computador computador = new Computador("intel i7", 70000);
        computador.setRam("16GB");

        Produto produto1 = new Moto("CBR",60000);
        Produto p2 = new Carro("Corrola", 110000);


        CalculadoraTest.calcularImpostos(produto1);
        System.out.println("--------------------");
        CalculadoraTest.calcularImpostos(computador);
        System.out.println("-------------------------");
        CalculadoraTest.calcularImpostos(p2);
    }
}
