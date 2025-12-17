package ProgramacaoLogicaJavaMaratona.ProgramaçãoOrientadaInterface.Service;

import ProgramacaoLogicaJavaMaratona.ProgramaçãoOrientadaInterface.Repositorio.Repositorio;

public class RepositorioDeArquivo implements Repositorio {
    @Override
    public void imprime() {
        System.out.println("imprimindo o Arquivo ");
    }
}
