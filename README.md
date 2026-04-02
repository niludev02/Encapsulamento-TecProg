# Exercícios de Encapsulamento — Java

Exercícios práticos da disciplina de Programação Orientada a Objetos com foco em **encapsulamento**: atributos privados, getters/setters e regras de validação em métodos de negócio.

---

## 📁 Estrutura

```
model/
├── Carro.java
├── ContaBancaria.java
└── Produto.java
view/
└── Main.java
```

---

## Exercício 1 — Carro

Evolução do conceito de Carro com encapsulamento completo e cálculo do custo para encher o tanque.

### Atributos (todos `private`)

| Atributo | Tipo | Descrição |
|---|---|---|
| `marca` | `String` | Marca do carro |
| `modelo` | `String` | Modelo do carro |
| `ano` | `int` | Ano de fabricação |
| `capacidadeTanque` | `double` | Capacidade em litros |

### Método de negócio

```java
public double calcularCustoTanqueCheio(double valorGasolina)
```

Recebe o preço por litro e retorna `capacidadeTanque * valorGasolina`.

## Exercício 2 — ContaBancaria

Conta bancária com saldo protegido — o atributo `saldo` **não possui setter**. Ele só pode ser alterado pelos métodos `depositar` e `sacar`.

### Atributos (todos `private`)

| Atributo | Tipo | Descrição |
|---|---|---|
| `titular` | `String` | Nome do titular |
| `saldo` | `double` | Saldo atual (sem setter público) |

### Regras de negócio

| Método | Validação |
|---|---|
| `depositar(double valor)` | Valor deve ser `> 0` |
| `sacar(double valor)` | Valor deve ser `> 0` e `<= saldo` |

---

## Exercício 3 — Produto

Produto com setters que possuem validação embutida, impedindo dados inválidos antes mesmo de serem armazenados.

### Atributos (todos `private`)

| Atributo | Tipo | Descrição |
|---|---|---|
| `nome` | `String` | Nome do produto |
| `preco` | `double` | Preço unitário |
| `quantidadeEstoque` | `int` | Quantidade em estoque |

### Regras nos setters

| Setter | Regra |
|---|---|
| `setPreco(double preco)` | Bloqueia valores negativos |
| `setQuantidadeEstoque(int qtd)` | Bloqueia valores negativos |

## Conceito aplicado

> **Encapsulamento** é o princípio de esconder os detalhes internos de um objeto e expor apenas o necessário. Atributos `private` + métodos `public` controlados garantem que nenhum código externo coloque a classe em um estado inválido.

---
