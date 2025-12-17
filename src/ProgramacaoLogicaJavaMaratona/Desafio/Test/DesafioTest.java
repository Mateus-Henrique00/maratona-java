package ProgramacaoLogicaJavaMaratona.Desafio.Test;

import ProgramacaoLogicaJavaMaratona.Desafio.Aluno;
import ProgramacaoLogicaJavaMaratona.Desafio.Local;
import ProgramacaoLogicaJavaMaratona.Desafio.Professor;
import ProgramacaoLogicaJavaMaratona.Desafio.Seminario;

public class DesafioTest {
    public static void main(String[] args) {
        Aluno aluno = new Aluno(22, "mateus");
        Aluno aluno1 = new Aluno(24,"talita");
        Aluno aluno2 = new Aluno(40,"rosana");
        Aluno aluno3 = new Aluno(13,"vitoria");
        Aluno aluno4 = new Aluno(45,"edinor");
        Aluno aluno5 = new Aluno(2,"fred");

        Aluno[] alunos = {aluno,aluno1,aluno2,aluno3,aluno4,aluno5};


        Professor professor = new Professor("Java ", "Nelio alves");
        Professor professor1 = new Professor("foda em todas as linguagem ", "Gustavo guanabara");
        Professor[] professores = {professor, professor1};
        Seminario seminario = new Seminario("DevDojo",alunos,professores);


        Local local = new Local("Fortaleza");
        seminario.setLocal(local);
        seminario.imprime();




    }
}
