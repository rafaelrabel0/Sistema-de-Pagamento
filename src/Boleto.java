public class Boleto implements MetodoPagamento {

    private String codigoBarra;
    private String dataVencimento;

    public Boleto(String codigoBarra, String dataVencimento) {
        this.codigoBarra = codigoBarra;
        this.dataVencimento = dataVencimento;
    }

    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Gerando boleto no valor de R$" + valor + ".");
        System.out.println("Pagamento com boleto (" + this.codigoBarra + ") gerado.");
        System.out.println("Pague até " + this.dataVencimento + ".");
        return true;
    }
}