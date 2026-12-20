# Padrões de Projeto em Java

## Sobre o projeto

Projeto desenvolvido durante o curso de Desenvolvimento Back-End Java da EBAC, com o objetivo de aplicar três padrões de projeto (Design Patterns) em um contexto de comércio eletrônico.

A aplicação demonstra a utilização dos padrões Builder, Strategy e Factory para resolver diferentes problemas de construção de objetos, flexibilização de comportamentos e encapsulamento da criação de instâncias.

Cada padrão possui sua própria implementação, organizada em pacotes independentes, com demonstrações de funcionamento realizadas por meio da classe `Main`.

## Objetivos

- Aplicar padrões de projeto em um contexto próprio.
- Construir objetos complexos de maneira fluente.
- Encapsular algoritmos e permitir sua substituição em tempo de execução.
- Centralizar a criação de objetos relacionados.
- Reduzir o acoplamento entre classes.
- Consolidar conceitos de programação orientada a objetos.

## Tecnologias utilizadas

- Java 25
- IntelliJ IDEA
- Git
- GitHub

## Padrões de projeto implementados

| Padrão | Categoria | Aplicação |
|---|---|---|
| Builder | Criacional | Construção personalizada de produtos |
| Strategy | Comportamental | Estratégias de cálculo de frete |
| Simple Factory | Criacional | Criação de diferentes formas de pagamento |

### Builder

O padrão Builder foi utilizado para construir objetos da classe `Produto` de maneira progressiva e fluente, permitindo a definição de atributos obrigatórios e opcionais sem a necessidade de múltiplos construtores sobrecarregados.

**Atributos obrigatórios:**

- Nome
- Preço

**Atributos opcionais:**

- Categoria
- Descrição
- Marca
- Garantia em meses

A construção definitiva do objeto ocorre por meio do método `build()`, responsável pela validação dos atributos e pela instanciação do produto.

Exemplo de utilização:

```java
Produto computador = new Produto.Builder(
        "Computador Gamer",
        new BigDecimal("4500.00")
)
        .categoria("Informática")
        .descricao("Computador de alto desempenho")
        .marca("TechStore")
        .garantiaMeses(12)
        .build();
```

A implementação também utiliza encapsulamento e imutabilidade, impedindo que os atributos do produto sejam alterados após sua construção.

### Strategy

O padrão Strategy foi aplicado ao cálculo de fretes, permitindo que diferentes algoritmos sejam utilizados pela mesma calculadora e substituídos durante a execução do programa.

A interface `EstrategiaFrete` define o contrato que deve ser implementado pelas estratégias concretas.

| Estratégia | Tarifa por quilograma |
|---|---:|
| Frete econômico | R$ 5,00 |
| Frete expresso | R$ 12,00 |

A classe `CalculadoraFrete` depende da interface, e não diretamente das implementações concretas, permitindo a inclusão de novas estratégias sem modificar sua lógica de cálculo.

Exemplo de utilização:

```java
CalculadoraFrete calculadora =
        new CalculadoraFrete(new FreteEconomico());

calculadora.calcularFrete(5);

calculadora.setEstrategia(new FreteExpresso());

calculadora.calcularFrete(5);
```

A implementação demonstra o uso de polimorfismo, composição, injeção de dependência e desacoplamento.

### Factory

O padrão Simple Factory foi utilizado para centralizar e encapsular a criação de diferentes formas de pagamento.

A interface `Pagamento` estabelece um contrato comum para as implementações concretas:

- `PagamentoPix`
- `PagamentoCartao`

O enum `TipoPagamento` representa os tipos de pagamento disponíveis, garantindo segurança de tipos durante a seleção da implementação.

A classe `PagamentoFactory` é responsável por identificar o tipo solicitado e instanciar a classe correspondente, sem que o código cliente precise conhecer diretamente as implementações concretas.

Exemplo de utilização:

```java
Pagamento pagamento =
        PagamentoFactory.criarPagamento(TipoPagamento.PIX);

pagamento.pagar(new BigDecimal("250.00"));
```

Os pagamentos são simulados para fins educacionais, sem integração com serviços financeiros reais.

## Conceitos aplicados

Além dos padrões de projeto, foram utilizados os seguintes conceitos e recursos da linguagem Java:

- Programação orientada a objetos (POO)
- Encapsulamento
- Abstração
- Polimorfismo
- Imutabilidade
- Interfaces
- Composição de objetos
- Injeção de dependência
- Desacoplamento entre classes
- Classes internas estáticas
- Encadeamento de métodos
- Enums
- Expressões switch
- Validação de dados
- Tratamento de valores monetários com BigDecimal
- Organização de código em pacotes

## Estrutura do projeto

```text
padroes-de-projeto-solid/
├── src/
│   ├── builder/
│   │   └── Produto.java
│   ├── strategy/
│   │   ├── EstrategiaFrete.java
│   │   ├── FreteEconomico.java
│   │   ├── FreteExpresso.java
│   │   └── CalculadoraFrete.java
│   ├── factory/
│   │   ├── Pagamento.java
│   │   ├── PagamentoPix.java
│   │   ├── PagamentoCartao.java
│   │   ├── TipoPagamento.java
│   │   └── PagamentoFactory.java
│   └── Main.java
├── .gitignore
└── README.md
```

## Como executar

### Pré-requisitos

- JDK 25 instalado.
- IntelliJ IDEA ou outra IDE compatível com Java.
- Git instalado, caso deseje clonar o repositório.

### Execução

1. Clone ou baixe o repositório.
2. Abra o projeto na IDE de sua preferência.
3. Configure o JDK 25.
4. Execute a classe `Main.java`.

Não é necessário instalar bibliotecas ou dependências externas.

## Resultado da execução

A classe `Main` demonstra o funcionamento dos três padrões de projeto.

```text
========== BUILDER ==========
Produto{nome='Computador Gamer', preco=R$ 4500.00, categoria='Informática', descricao='Computador de alto desempenho', marca='TechStore', garantiaMeses=12}
Produto{nome='Teclado Mecânico', preco=R$ 250.00, categoria='Periféricos', descricao='null', marca='null', garantiaMeses=0}

========== STRATEGY ==========
Frete econômico: R$ 25,00
Frete expresso: R$ 60,00

========== FACTORY ==========
Pagamento via Pix: R$ 250,00
Pagamento via cartão: R$ 250,00
```

Os atributos opcionais não informados durante a construção dos produtos permanecem com seus valores padrão.

## Validação

- [x] Construção de objetos utilizando o Builder.
- [x] Definição de diferentes atributos opcionais.
- [x] Implementação de duas estratégias de frete.
- [x] Substituição de estratégias em tempo de execução.
- [x] Criação de diferentes formas de pagamento por meio da Factory.
- [x] Demonstração dos três padrões no console.
- [x] Compilação e execução sem erros.

## Autor

**André Franco da Rocha**

GitHub: [AndreRocksz](https://github.com/AndreRocksz)

Projeto acadêmico desenvolvido como atividade prática do curso de Desenvolvimento Back-End Java da EBAC.