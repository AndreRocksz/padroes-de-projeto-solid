package factory;

import java.math.BigDecimal;

public class PagamentoCartao implements Pagamento {

    @Override
    public void pagar(BigDecimal valor) {
        System.out.printf(
                "Pagamento via cartão: R$ %.2f%n", valor
        );
    }
}
