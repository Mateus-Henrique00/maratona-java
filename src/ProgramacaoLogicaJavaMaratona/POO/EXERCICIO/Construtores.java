package ProgramacaoLogicaJavaMaratona.POO.EXERCICIO;

public class Construtores {

    private String nome;
    private int idade;
    private char sexo;
    public static String dataNascimento;
// aprendendo sobrcarga de construtor.
    public Construtores(String nome, int idade, char sexo) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
    }

    public Construtores(String nome, int idade, char sexo, String dataNascimento) {
        this(nome, idade, sexo);
        Construtores.dataNascimento = dataNascimento;
    }

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.sexo);
        System.out.println(Construtores.dataNascimento);
    }
}