package ProgramacaoLogicaJavaMaratona.POO.EXERCICIO;

public class Pessoa {
    private String nome;
    private int idade;

    public void imprimi(){
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println("Dados Cadastrados.");

    }

    public String getNome(String nome) {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void calcularIdade(int ano){
         int anoAtual = 2025;
         this.idade = anoAtual - ano;
        System.out.println("idade do mateus "+ this.idade +" anos");



    }

    public void calcularAno(int ano){
        int soma = this.idade + ano;
        System.out.println("ano atual " + soma);
    }
}
