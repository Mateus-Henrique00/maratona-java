package ProgramacaoLogicaJavaMaratona.EnumTest;

import ProgramacaoLogicaJavaMaratona.Enumerations.Pedido;
import ProgramacaoLogicaJavaMaratona.Enumerations.ProcessoPedido;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Oque deseja comer Hoje? ");
        String pedidos = sc.nextLine();
        Pedido pedido = new Pedido(pedidos, ProcessoPedido.PREPARANDO);
        System.out.println(pedido);
        System.out.println("meu pedido ja saiu?");
        System.out.println("Seu Pedido estar " + ProcessoPedido.NO_CAMINHO);
        System.out.println(ProcessoPedido.ENTREGUE);
    }
}