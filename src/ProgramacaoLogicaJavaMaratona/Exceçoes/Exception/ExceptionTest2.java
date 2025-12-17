package ProgramacaoLogicaJavaMaratona.Exceçoes.Exception;

import java.io.File;
import java.io.IOException;

public class ExceptionTest2 {
    public static void main(String[] args) {
        try {
            criarArquivo();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void criarArquivo() throws IOException {
        File file = new File("arquivo\\Texte.txt");

        boolean iscreado = file.createNewFile();
        System.out.println("Arquivo criado " + iscreado);

    }
}
