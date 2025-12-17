package ProgramacaoLogicaJavaMaratona.POO.EXERCICIO;

public class Funcionario {

    public String nome;
    public double salario;
    public int idade;


    public void imprimirDados(String nome, double salario, int idade){

        System.out.println("Dados do Funcionario:");
        System.out.println("NOME: " + nome + " \nidade " + idade + " \nSalario " + salario);
   }

    public void mediaSalrio(double s1 , double s2, double s3){
        double soma = (s1 + s2 + s3) / 3;
        System.out.println("media Salarial: " + soma);


    }
}
