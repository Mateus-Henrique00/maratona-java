package ProgramacaoLogicaJavaMaratona.Teste;

import ProgramacaoLogicaJavaMaratona.POO.EXERCICIO.Funcionario;

public class funcionarioTeste {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();

        funcionario.imprimirDados("mateus", 5100, 22);
        funcionario.mediaSalrio(5100,2000,1000);
    }
}
