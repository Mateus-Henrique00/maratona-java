package ProgramacaoLogicaJavaMaratona.ClassesAbstratas;

public class Auxiliar extends Funcionario{
    public Auxiliar(String nome, String cargo, double salario) {
        super(nome, cargo, salario);
    }

    @Override
    public void comissãoSalario() {
        this.salario = this.salario + this.salario * 0.2;
    }

    @Override
    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.salario);
        System.out.println(this.cargo);
    }

    @Override
    public String toString() {
        return "Auxiliar{" +
                "nome='" + nome + '\'' +
                ", cargo='" + cargo + '\'' +
                ", salario='" + salario + '\'' +
                '}';
    }
}
