package ProgramacaoLogicaJavaMaratona.Logica;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Para saber se o numero é impar ou par. Digite um numero para saber:");
        double valor = sc.nextDouble();

        if (valor % 2 == 0){
            System.out.println("O valor é PAR ");
        }
        else{
            System.out.println("O valor é IMPAR");
        }

    }

}
