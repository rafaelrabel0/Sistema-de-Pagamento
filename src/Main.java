public class Main {

    public static void realizarPagamento(MetodoPagamento metodo, double valor) {
        System.out.println("--- Iniciando Pagamento ---");

        boolean sucesso = metodo.processarPagamento(valor);

        if (sucesso) {
            System.out.println("Status: Operação bem-sucedida.");
        } else {
            System.out.println("Status: Falha na operação.");
        }
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {

        MetodoPagamento cartao = new CartaoCredito(
                "1234.5678.9012.3456",
                "J. Silva",
                "12/28"
        );

        MetodoPagamento boleto = new Boleto(
                "34191.79001 01024.350308 04353.601000 6 95290000019900",
                "10/11/2025"
        );

        MetodoPagamento pix = new Pix("a1b2c3d4-e5f6-4a7b-8c9d-e0f1a2b3c4d5");

        realizarPagamento(cartao, 199.90);
        realizarPagamento(boleto, 350.00);
        realizarPagamento(pix, 75.50);
    }
}