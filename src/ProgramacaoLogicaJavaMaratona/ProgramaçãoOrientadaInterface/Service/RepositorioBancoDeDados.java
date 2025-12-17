package ProgramacaoLogicaJavaMaratona.ProgramaçãoOrientadaInterface.Service;

import ProgramacaoLogicaJavaMaratona.ProgramaçãoOrientadaInterface.Repositorio.Repositorio;

public class RepositorioBancoDeDados implements Repositorio {
    @Override
    public void imprime() {
        System.out.println("imprimindo do Banco de dados");
    }
}
