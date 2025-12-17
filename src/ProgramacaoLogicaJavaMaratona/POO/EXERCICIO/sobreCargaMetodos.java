package ProgramacaoLogicaJavaMaratona.POO.EXERCICIO;

public class sobreCargaMetodos {

    private int resul = 0;
    public int soma(int x, int y){
        return x + y;
    }
    public double soma(double x, double y){
        return x + y ;
    }
    public int soma(int x, int y, int i){
        this.resul = y + x + i;
        return this.resul;
    }

    public void imprimi(){
        System.out.println(this.resul);
    }
}
