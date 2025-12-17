package ProgramacaoLogicaJavaMaratona.Exceçoes.Exception;

import java.io.File;
import java.io.IOException;

public class ExceptionTest {
    public static void main(String[] args) {
        criarArquivo();
    }


    public static void criarArquivo(){
        File file = new File("arquivo\\Texte.txt");

        try {

            boolean iscreado = file.createNewFile();
            System.out.println("Arquivo criado "+ iscreado);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
