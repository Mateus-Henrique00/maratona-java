package ProgramacaoLogicaJavaMaratona.Desafio;

public class Seminario {
    private String titulo;
    private Local local;
    private Aluno[] alunos;
    private Professor[] professores;

    public Seminario(String titulo) {
        this.titulo = titulo;
    }

    public Seminario(String titulo, Aluno[] alunos) {
        this.titulo = titulo;
        this.alunos = alunos;
    }

    public Seminario(String titulo, Aluno[] alunos,Professor[] professores) {
        this.titulo = titulo;
        this.alunos = alunos;
        this.professores = professores;
    }



    public void imprime(){
        System.out.println("Local do evento: " + local.getEndereco());
        System.out.println("Nome do evento: " + this.titulo);
        System.out.println();
        if (alunos == null) return;
        System.out.println("----Lista de Alunos-----");
        for (Aluno aluno : alunos) {
            System.out.println("Nome: " + aluno.getNome() + " \nidade: " + aluno.getIdade() + " Anos");

        }
        System.out.println();
        System.out.println("----Lista de Professores-----");
        for (Professor professor : professores) {
            System.out.println(professor.getNome() + " " + professor.getEspecialidade());

        }


    }

    public Professor[] getProfessores() {
        return professores;
    }

    public void setProfessores(Professor[] professores) {
        this.professores = professores;
    }

    public Aluno[] getAlunos() {
        return alunos;
    }

    public void setAlunos(Aluno[] alunos) {
        this.alunos = alunos;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
