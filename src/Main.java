import ProgramacaoLogicaJavaMaratona.POO.EXERCICIO.Funcionario;

import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        Locale.setDefault(Locale.US);

        funcionario.imprimirDados("mateus", 5000, 22);
        funcionario.mediaSalrio(5100,2000,1000);






    }
}