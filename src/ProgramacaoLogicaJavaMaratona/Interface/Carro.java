package ProgramacaoLogicaJavaMaratona.Interface;

public class Carro implements Veiculo {
    public String nome;
    public String marca;

    public Carro(String nome) {
        this.nome = nome;
    }

    public Carro(String nome, String marca) {
        this.nome = nome;
        this.marca = marca;
    }

    @Override
    public void acelerar() {
        System.out.println("Acelerando a " + this.nome);
    }

    @Override
    public void frear() {

    }

    @Override
    public void Marcha() {
        Veiculo.super.Marcha();
    }

    @Override
    public void marca() {
        System.out.println(this.marca);
    }
}
