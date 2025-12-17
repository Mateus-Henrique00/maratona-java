package ProgramacaoLogicaJavaMaratona.Associação;

public class Estadio {
    private String nome;


    public Estadio(String nome) {
        this.nome = nome;
    }

    public void imprime(){
        System.out.println("Estadio: " + this.nome);
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
