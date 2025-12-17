package ProgramacaoLogicaJavaMaratona.Associação;

public class Torcedor {
    private String nome;
    private Time time;

    public Torcedor(String nome) {
        this.nome = nome;
    }

    public void imprime(){
        System.out.println("Time: " + time.getNome());
        System.out.println(this.nome);
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
