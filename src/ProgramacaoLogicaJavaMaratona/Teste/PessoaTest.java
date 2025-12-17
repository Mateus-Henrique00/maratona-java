package ProgramacaoLogicaJavaMaratona.Teste;

import ProgramacaoLogicaJavaMaratona.POO.EXERCICIO.Pessoa;

import java.util.Scanner;

public class PessoaTest {
    public static void main(String[] args){
        Pessoa pessoa = new Pessoa();
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o ano que nasceu: ");
        int ano = sc.nextInt();

        pessoa.setNome("mateus");

        pessoa.calcularIdade(ano);
        pessoa.calcularAno(2003);


        //pessoa.imprimi();
    }
}
