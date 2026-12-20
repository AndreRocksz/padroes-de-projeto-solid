package builder;

import java.math.BigDecimal;

public class Produto {

    private final String nome;
    private final BigDecimal preco;
    private final String categoria;
    private final String descricao;
    private final String marca;
    private final int garantiaMeses;

    private Produto(Builder builder) {
        this.nome = builder.nome;
        this.preco = builder.preco;
        this.categoria = builder.categoria;
        this.descricao = builder.descricao;
        this.marca = builder.marca;
        this.garantiaMeses = builder.garantiaMeses;
    }

    public static class Builder {

        private String nome;
        private BigDecimal preco;

        private String categoria;
        private String descricao;
        private  String marca;
        private int garantiaMeses;

        public Builder (String nome, BigDecimal preco) {
            this.nome = nome;
            this.preco = preco;
        }

        public Builder categoria(String categoria) {
            this.categoria = categoria;
            return this;
        }

        public Builder descricao(String descricao) {
            this.descricao = descricao;
            return this;
        }

        public Builder marca(String marca) {
            this.marca = marca;
            return this;
        }

        public Builder garantiaMeses(int garantiaMeses) {
            this.garantiaMeses = garantiaMeses;
            return this;
        }

        public Produto build() {
            if (nome == null || nome.isBlank()) {
                throw new IllegalArgumentException(
                        "O nome do produto é obrigatório."
                );
            }

            if (preco == null || preco.signum() <= 0) {
                throw new IllegalArgumentException(
                        "O preço deve ser maior que zero."
                );
            }

            if (garantiaMeses < 0) {
                throw new IllegalArgumentException(
                        "A garantia não pode ser negativa."
                );
            }

            return new Produto(this);
        }
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", preco=R$ " + preco +
                ", categoria='" + categoria + '\'' +
                ", descricao='" + descricao + '\'' +
                ", marca='" + marca + '\'' +
                ", garantiaMeses=" + garantiaMeses +
                '}';
    }
}
