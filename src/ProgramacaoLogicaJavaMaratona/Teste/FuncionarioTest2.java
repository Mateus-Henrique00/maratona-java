package ProgramacaoLogicaJavaMaratona.Teste;

import ProgramacaoLogicaJavaMaratona.POO.EXERCICIO.Funcionario2;

public class FuncionarioTest2 {
    public static void main(String[] args) {
        Funcionario2 funcionario2 = new Funcionario2();

        funcionario2.nome = "Mateus henrique";
        funcionario2.salarios = new double[]{5100,2000,1000};
        funcionario2.idade = 22;


        funcionario2.imprimir();
        funcionario2.mediaSalario();
    }
}
