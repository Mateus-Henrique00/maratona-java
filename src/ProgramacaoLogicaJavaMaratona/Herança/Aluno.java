package ProgramacaoLogicaJavaMaratona.Herança;

public class Aluno extends Pessoa {
    private String Turma;

    public void imprime(){
        super.imprime();
        System.out.println(this.Turma);
        System.out.println("------------------");
    }


    public String getTurma() {
        return Turma;
    }

    public void setTurma(String turma) {
        Turma = turma;
    }
}
