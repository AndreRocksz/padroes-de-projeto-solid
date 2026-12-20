package factory;

import java.math.BigDecimal;

public class PagamentoPix implements Pagamento {

    @Override
    public void pagar(BigDecimal valor) {
        System.out.printf(
                "Pagamento via Pix: R$ %.2f%n", valor
        );
    }
}
