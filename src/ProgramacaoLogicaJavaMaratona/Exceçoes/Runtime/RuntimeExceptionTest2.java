package ProgramacaoLogicaJavaMaratona.Exceçoes.Runtime;

import java.util.Scanner;

public class RuntimeExceptionTest2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nome = teclado.nextLine();
        imprime(nome);

    }

    public static void imprime(String nome){
        //VERIFICAÇÃO SE O USUARIO DIGITAR ALGO QUE NÃO SEJA STRING
       if (nome.matches(".*\\d.*")){

           throw new IllegalArgumentException("Digite um nome valido.");
       }
        System.out.println("nome legal");
    }

}
