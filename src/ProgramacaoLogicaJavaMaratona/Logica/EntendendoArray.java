package ProgramacaoLogicaJavaMaratona.Logica;

public class EntendendoArray {
    public static void main(String[] args) {

        String [] nomes = new String[5];
        nomes[0] = "mateus";
        nomes[1] = "talita";
        nomes[2] = "vitoria";
        nomes[3] = "rosana";
        nomes[4] = "edinor";

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
    }
    
}
