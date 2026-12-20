import builder.Produto;
import factory.PagamentoCartao;
import strategy.CalculadoraFrete;
import strategy.FreteEconomico;
import strategy.FreteExpresso;
import factory.Pagamento;
import factory.PagamentoFactory;
import factory.TipoPagamento;

import java.math.BigDecimal;

public class Main {

    static void main(String[] args) {

        System.out.println("========== BUILDER ==========");

        Produto computador = new Produto.Builder(
                "Computador Gamer",
                new BigDecimal("4500.00")
        )
                .categoria("Informática")
                .descricao("Computador de alto desempenho")
                .marca("TechStore")
                .garantiaMeses(12)
                .build();

        Produto teclado = new Produto.Builder(
                "Teclado Mecânico",
                new BigDecimal("250.00")
        )
                .categoria("Periféricos")
                .build();

        System.out.println(computador);
        System.out.println(teclado);

        System.out.println("\n========== STRATEGY ==========");

        CalculadoraFrete calculadora =
                new CalculadoraFrete(new FreteEconomico());

        System.out.printf(
                "Frete econômico: R$ %.2f%n",
                calculadora.calcularFrete(5)
        );

        calculadora.setEstrategia(new FreteExpresso());

        System.out.printf(
                "Frete expresso: R$ %.2f%n",
                calculadora.calcularFrete(5)
        );

        System.out.println("\n========== FACTORY ==========");

        BigDecimal valorCompra = new BigDecimal("250.00");

        Pagamento pagamentoPix =
                PagamentoFactory.criarPagamento(TipoPagamento.PIX);

        pagamentoPix.pagar(valorCompra);

        Pagamento pagamentoCartao =
                PagamentoFactory.criarPagamento(TipoPagamento.CARTAO);

        pagamentoCartao.pagar(valorCompra);
    }
}
