package ProgramacaoLogicaJavaMaratona.HerançaTest;

import ProgramacaoLogicaJavaMaratona.Herança.Aluno;
import ProgramacaoLogicaJavaMaratona.Herança.Pessoa;

public class Test1 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("mateus henrique");
        pessoa.setIdade(22);
        Aluno aluno = new Aluno();
        aluno.setTurma("Terceiro ano");
        aluno.setNome("jose viana");
        aluno.setIdade(40);
        aluno.imprime();
        pessoa.imprime();
    }
}
