package ProgramacaoLogicaJavaMaratona.AssociaçãoTest;

import ProgramacaoLogicaJavaMaratona.Associação.Estadio;
import ProgramacaoLogicaJavaMaratona.Associação.Time;
import ProgramacaoLogicaJavaMaratona.Associação.Torcedor;

public class EstadioTest {
    public static void main(String[] args) {
        Estadio estadio = new Estadio("castelão");
        Torcedor torcedor = new Torcedor("Tuf");
        Torcedor torcedor1 = new Torcedor("JGT");
        Torcedor[] torcedors = {torcedor,torcedor1};
        for (Torcedor torcedor2 : torcedors) {
            
        }


        Time time = new Time("Fortaleza");
        torcedor.setTime(time);
        time.setTorcedor(torcedors);

        estadio.imprime();
        torcedor.imprime();
    }
}
