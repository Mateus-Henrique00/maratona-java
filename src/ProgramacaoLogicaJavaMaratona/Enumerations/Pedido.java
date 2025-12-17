package ProgramacaoLogicaJavaMaratona.Enumerations;

public class Pedido {
    private String lanche;
    private ProcessoPedido processoPedido;


    public Pedido(String lanche, ProcessoPedido processoPedido) {
        this.lanche = lanche;
        this.processoPedido = processoPedido;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "lanche='" + lanche + '\'' +
                ", processoPedido=" + processoPedido +
                '}';
    }

    public String getLanche() {
        return lanche;
    }

    public void setLanche(String lanche) {
        this.lanche = lanche;
    }

    public ProcessoPedido getProcessoPedido() {
        return processoPedido;
    }

    public void setProcessoPedido(ProcessoPedido processoPedido) {
        this.processoPedido = processoPedido;
    }
}
