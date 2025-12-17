package ProgramacaoLogicaJavaMaratona.POO.EXERCICIO;

public class Pet {
    public String[] nomes = new String[3];



    public void imprime(){
        for (String no : nomes){
            System.out.println(no);

        }


        //System.out.println(this.nomes[0]);
       // System.out.println(this.nomes[1]);
      //  System.out.println(this.nomes[2]);
    }


    public String[] getNomes() {
        return nomes;
    }

    public void setNomes(String[] nomes) {
        this.nomes = nomes;
    }
}

