package ProgramacaoLogicaJavaMaratona.ClassesAbstratas;

public abstract class Funcionario {
    protected String nome;
    protected String cargo;
    protected double salario;

    public Funcionario(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;

    }

    public Funcionario(String nome, String cargo, double salario) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        comissãoSalario();
    }

    public abstract void comissãoSalario();

    public abstract void imprime();




}
