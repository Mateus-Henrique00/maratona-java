package ProgramacaoLogicaJavaMaratona.ProgramaçãoOrientadaInterface.Test;

import ProgramacaoLogicaJavaMaratona.ProgramaçãoOrientadaInterface.Repositorio.Repositorio;
import ProgramacaoLogicaJavaMaratona.ProgramaçãoOrientadaInterface.Service.RepositorioBancoDeDados;
import ProgramacaoLogicaJavaMaratona.ProgramaçãoOrientadaInterface.Service.RepositorioDeArquivo;

public class RepositorioTest {
    public static void main(String[] args) {
        Repositorio repo = new RepositorioBancoDeDados();
        repo.imprime();
    }
}
