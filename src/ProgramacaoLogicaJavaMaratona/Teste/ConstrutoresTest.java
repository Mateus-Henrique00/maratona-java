package ProgramacaoLogicaJavaMaratona.Teste;

import ProgramacaoLogicaJavaMaratona.POO.EXERCICIO.Construtores;

public class ConstrutoresTest {
    public static void main(String[] args) {
        Construtores construtores = new Construtores("mateus", 22,'M', "08/02/2003");
       // construtores construtores = new Construtores(22);

        Construtores.dataNascimento = "8875747";
        construtores.imprime();
    }
}
