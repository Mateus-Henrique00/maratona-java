package ProgramacaoLogicaJavaMaratona.abstrataTest;

import ProgramacaoLogicaJavaMaratona.ClassesAbstratas.Auxiliar;
import ProgramacaoLogicaJavaMaratona.ClassesAbstratas.Desenvolvedor;



public class Test {
    public static void main(String[] args) {

        Desenvolvedor dev = new Desenvolvedor("joao", "DEVJava",5000);
        //System.out.println(dev);
        Auxiliar au = new Auxiliar("mario", "Auxiliar", 2000);
        //System.out.println(au);

        dev.imprime();
        au.imprime();

    }
}
