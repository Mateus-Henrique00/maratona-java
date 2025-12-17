package ProgramacaoLogicaJavaMaratona.Logica;

public class ArrayMultidimencional {
    public static void main(String[] args) {
        String[][] nomes = new String[3][3];

        nomes[0][0] = "mateus";
        nomes[0][1] = "talita";
        nomes[0][2] = "rosana";

        nomes[1][0] = "nazare";
        nomes[1][1] = "vitoria";
        nomes[1][2] = "edinor";

        nomes[2][0] = "mia";
        nomes[2][1] = "fred";
        nomes[2][2] = "theo";

        for (int i = 0; i < nomes.length; i++) {
            for (int j = 0; j < nomes[0].length; j++) {

                System.out.println(nomes[i][j]);

            }

        }

    }
}
