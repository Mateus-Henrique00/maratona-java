package ProgramacaoLogicaJavaMaratona.ClassesAbstratas;

public class Desenvolvedor extends Funcionario{



    public Desenvolvedor(String nome, String cargo, double salario) {
        super(nome, cargo, salario);
    }

    @Override
    public void comissãoSalario() {
        this.salario = this.salario + this.salario * 0.1;
    }

    @Override
    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.salario);
        System.out.println(this.cargo);
        System.out.println("--------------------");
    }

    @Override
    public String toString() {
        return "Desenvolvedor{" +
                "nome='" + nome + '\'' +
                ", cargo='" + cargo + '\'' +
                ", salario=" + salario +
                '}';
    }
}
