package ProgramacaoLogicaJavaMaratona.POO.EXERCICIO;

public class Carro {

    private String nome;
    private String modelo;
    private int ano;
    private String HP;


    public void init(String nome, String modelo, int ano) {
        this.nome = nome;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void init(String nome, String modelo, int ano, String HP) {
        this.init(nome,modelo,ano);
        this.HP = HP;
    }

    public void imprime(){
        System.out.print("nome: " + this.nome + " modelo: " + this.modelo);
    }


    public void imprimi(){
        System.out.println(this.nome);
        System.out.println(this.modelo);
        System.out.println(this.ano);
        System.out.println(this.HP);
    }

    public void andar(int v){
        System.out.println("andando a " + v + "KM...");
    }
    public void parar(){
        System.out.println("parar!");
    }

    public int encherTanque(int encher){
        return encher;
    }

    public String getHP() {
        return HP;
    }

    public void setHP(String HP) {
        this.HP = HP;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }
}
