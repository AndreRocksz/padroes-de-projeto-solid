package factory;

public class PagamentoFactory {

    public static Pagamento criarPagamento(TipoPagamento tipo) {

        if (tipo == null) {
            throw new IllegalArgumentException(
                    "O tipo de pagamento deve ser informado."
            );
        }

        return switch (tipo) {
            case PIX ->  new PagamentoPix();
            case CARTAO ->   new PagamentoCartao();
        };
    }
}
