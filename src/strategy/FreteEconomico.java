package strategy;

import java.math.BigDecimal;

public class FreteEconomico implements EstrategiaFrete {

    @Override
    public BigDecimal calcular(double pesoKg) {
        return BigDecimal.valueOf(pesoKg)
                .multiply(new BigDecimal("5.00"));
    }
}
