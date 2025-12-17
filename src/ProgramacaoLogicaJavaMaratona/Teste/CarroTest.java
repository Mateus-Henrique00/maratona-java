package ProgramacaoLogicaJavaMaratona.Teste;

import ProgramacaoLogicaJavaMaratona.POO.EXERCICIO.Carro;

public class CarroTest {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.init("ferrari", "italia", 2015, "1000HP");
        //carro.init("mustang", "GT", 2015);
        carro.imprimi();
        carro.imprime();

        carro.andar(100);
    }


}
