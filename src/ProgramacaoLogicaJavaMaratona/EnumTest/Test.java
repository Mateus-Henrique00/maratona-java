package ProgramacaoLogicaJavaMaratona.EnumTest;

import ProgramacaoLogicaJavaMaratona.Enumerations.Carro;
import ProgramacaoLogicaJavaMaratona.Enumerations.TipoCarro;

public class Test {
    public static void main(String[] args) {
        Carro carro = new Carro("gol",TipoCarro.CARRO_POPUPAR);
        Carro carro1 = new Carro("Ferrari", TipoCarro.CARRO_ESPORTIVO);
        System.out.println(carro);
        System.out.println(carro1);



    }
}
