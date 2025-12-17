package ProgramacaoLogicaJavaMaratona.AssociaçãoTest;

import ProgramacaoLogicaJavaMaratona.Associação.Jogador;
import ProgramacaoLogicaJavaMaratona.Associação.Time;

public class Test {
    public static void main(String[] args) {
        Jogador jogador = new Jogador("Neymar");
        Time time = new Time("Bacelona");
        jogador.setTime(time);
        jogador.imprime();
    }
}
