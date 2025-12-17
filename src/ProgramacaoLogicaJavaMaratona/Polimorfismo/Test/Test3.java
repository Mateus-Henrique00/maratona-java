package ProgramacaoLogicaJavaMaratona.Polimorfismo.Test;

import ProgramacaoLogicaJavaMaratona.Polimorfismo.Carro;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Computador;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Moto;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Produto;
import ProgramacaoLogicaJavaMaratona.Polimorfismo.Serviço.CalculadoraTest;

public class Test3 {
    public static void main(String[] args) {
        // aplicando a referencia generica
        Produto computador = new Computador("i7", 70000);




        Produto moto = new Moto("CBR",60000);

        CalculadoraTest.calcularImpostos(moto);
        System.out.println("--------------------");
        CalculadoraTest.calcularImpostos(computador);
    }
}
