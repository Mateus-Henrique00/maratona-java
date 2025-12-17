package ProgramacaoLogicaJavaMaratona.Interface;

public interface Veiculo extends Marca{

    void acelerar();
    void frear();

    default void Marcha(){
        System.out.println("estou de 5° marcha");
    }


}
