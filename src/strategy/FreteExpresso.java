package strategy;

import java.math.BigDecimal;

public class FreteExpresso implements EstrategiaFrete {

    @Override
    public BigDecimal calcular(double pesoKg) {
        return BigDecimal.valueOf(pesoKg)
                .multiply(new BigDecimal("12.00"));
    }
}
