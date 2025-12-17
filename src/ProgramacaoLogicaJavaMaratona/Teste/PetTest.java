package ProgramacaoLogicaJavaMaratona.Teste;

import ProgramacaoLogicaJavaMaratona.POO.EXERCICIO.Pet;

import java.util.Scanner;

public class PetTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pet pet = new Pet();
        System.out.println("Digite o nome do primeiro Pet: ");

        pet.nomes[0] = sc.nextLine();
        pet.nomes[1] = "Mia";
        pet.nomes[2] = "Fred";

        pet.imprime();


    }
}
