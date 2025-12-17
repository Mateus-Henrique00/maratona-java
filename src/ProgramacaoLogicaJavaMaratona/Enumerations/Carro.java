package ProgramacaoLogicaJavaMaratona.Enumerations;

public class Carro {
    private String nome;
    private TipoCarro tipoCarro;


    public Carro(String nome, TipoCarro tipoCarro) {
        this.nome = nome;
        this.tipoCarro = tipoCarro;
    }

    @Override
    public String toString() {
        return "Carro{" +
                "nome='" + nome + '\'' +
                ", tipoCarro=" + tipoCarro +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoCarro getTipoCarro() {
        return tipoCarro;
    }

    public void setTipoCarro(TipoCarro tipoCarro) {
        this.tipoCarro = tipoCarro;
    }
}
