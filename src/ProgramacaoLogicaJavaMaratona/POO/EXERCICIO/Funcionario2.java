package ProgramacaoLogicaJavaMaratona.POO.EXERCICIO;

public class Funcionario2 {
    public String nome;
    public double [] salarios;
    public int idade;

    public void imprimir(){
        System.out.println(this.nome);
        System.out.println(this.idade);
        for (double salario : salarios) {
            System.out.println(salario);
        }
    }

    public void mediaSalario(){
        double media = 0;
        for (double salario: salarios){
            media += salario;
        }
        media /= salarios.length;
        System.out.println("Media salarial " + media);
    }
}
