package ProgramacaoLogicaJavaMaratona.Teste;

import ProgramacaoLogicaJavaMaratona.POO.EXERCICIO.Empresa;

import java.sql.SQLOutput;
import java.util.Scanner;

public class EmpresaTest {
    public static void main(String[] args) {
        Empresa empresa = new Empresa();
        Scanner sc = new Scanner(System.in);
        double caixa = 0;
        System.out.println("digite valor do caixa: ");
        caixa = sc.nextDouble();

        System.out.println("digite valor do caixa: ");
        caixa = sc.nextDouble();


        empresa.setCaixaDaLoja(caixa);
        empresa.setSalario(3000);
        empresa.setFaturamento(17000);

        System.out.println(empresa.getSalario());
    }
}
