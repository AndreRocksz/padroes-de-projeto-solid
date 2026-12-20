package strategy;

import java.math.BigDecimal;
import java.util.Objects;

public class CalculadoraFrete {

    private EstrategiaFrete estrategia;

    public CalculadoraFrete(EstrategiaFrete estrategia) {
        setEstrategia(estrategia);
    }

    public void setEstrategia(EstrategiaFrete estrategia) {
        this.estrategia = Objects.requireNonNull(estrategia);
    }

    public BigDecimal calcularFrete(double pesoKg) {
        if (!Double.isFinite(pesoKg) || pesoKg <= 0) {
            throw new IllegalArgumentException(
                    "O peso deve ser válido e maior que zero."
            );
        }

        return estrategia.calcular(pesoKg);
    }
}
