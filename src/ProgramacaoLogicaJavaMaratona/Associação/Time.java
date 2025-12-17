package ProgramacaoLogicaJavaMaratona.Associação;

public class Time {
    private String nome;
    private Torcedor[] torcedor;

    public Time(String nome) {
        this.nome = nome;
    }



    public Torcedor[] getTorcedor() {
        return torcedor;
    }

    public void setTorcedor(Torcedor[] torcedor) {
        this.torcedor = torcedor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
