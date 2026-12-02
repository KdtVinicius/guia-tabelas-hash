# Soma de pares

[Guia de estudos](../../docs/guia-de-estudos.md) · [Aplicações](../../docs/07-aplicacoes-praticas.md) · Solução: [Main.java](Main.java)

## Título

Encontrando dois valores cuja soma é um alvo.

## Dificuldade

Intermediário.

## Enunciado

Uma empresa tem uma lista de valores de transações. Determine se existem dois elementos, em posições diferentes, cuja soma seja igual a um valor informado.

Se existir mais de um par, imprima aquele cujo **segundo índice seja o menor possível**. Se ainda houver empate, escolha o **menor primeiro índice**. Os índices começam em zero. O primeiro índice é sempre menor que o segundo.

Se nenhum par existir, imprima `IMPOSSIVEL`.

## Contextualização

A força bruta testa todos os pares. Com `N` até 200.000, isso passa de dezenas de bilhões de somas. A tabela hash guarda os valores já visitados. Para cada posição `j`, a pergunta vira "o complemento `alvo - valor[j]` já apareceu antes?".

## Entrada

A primeira linha contém `N`. A segunda contém `N` inteiros, que podem ser negativos e podem se repetir. A terceira contém o alvo. Números podem estar separados por qualquer espaço em branco.

```text
6
2 7 11 15 3 6
9
```

## Saída

Dois índices separados por um espaço, ou a palavra `IMPOSSIVEL`. Nada além disso.

```text
0 1
```

## Restrições

- `2 <= N <= 200000`
- Os valores cabem em inteiro de 64 bits (`long`).
- Valores podem ser negativos e podem se repetir.
- O mesmo elemento não pode ser usado duas vezes.

## Explicação do exemplo

Índices e valores:

```text
índice:  0  1   2   3  4  5
valor:   2  7  11  15  3  6
```

Pares que somam 9: `(0, 1)`, porque `2 + 7 = 9`, e `(4, 5)`, porque `3 + 6 = 9`. O segundo índice 1 é menor que 5, então a resposta é `0 1`. Um algoritmo que devolve o último par que encontrar está errado neste enunciado.

## Estratégia

Percorra `j` de `0` até `N - 1`. Calcule `complemento = alvo - valor[j]`. Consulte um `HashMap<Long, Integer>` que associa cada valor já visto ao **menor** índice em que ele apareceu.

Se o complemento está no mapa, o índice guardado é menor que `j` e diferente de `j`. Esse par é a resposta: como `j` cresce, o primeiro sucesso tem o menor segundo índice. Como o mapa guarda o menor índice de cada valor, o primeiro índice também é o menor possível para esse complemento. O complemento de `valor[j]` é único, então não existe outro candidato de primeiro índice na mesma posição `j`.

Grave `valor[j]` com `putIfAbsent` **depois** da consulta. Assim um único `5` não forma par com ele mesmo quando o alvo é `10`. Dois cincos em índices diferentes formam par, porque o segundo encontra o índice do primeiro.

A leitura usa `BufferedReader` e `StringTokenizer`. A resposta sai assim que o par é encontrado.

## Complexidade

- Tempo esperado: `O(n)`, uma consulta e uma inserção por posição.
- Pior caso: `O(n²)` se todas as chaves colidirem no mesmo balde. Com `hashCode` de `Long`, o caso esperado é o que importa para `N = 200000`.
- Espaço: `O(n)` para o mapa.

## Como executar

```bash
javac -encoding UTF-8 Main.java
java Main
```

## Casos de teste adicionais

**Caso 1. Menor segundo índice não é o par do final, e o menor primeiro índice desempata**

Valores `9, 2, 2, 7`, alvo `9`. Os pares são `(1, 3)` e `(2, 3)`. O segundo índice é 3 nos dois; o menor primeiro índice é 1.

```text
4
9 2 2 7
9
```

```text
1 3
```

Guardar o último índice do valor `2`, em vez do menor, produziria `2 3` e estaria errado.

**Caso 2. O par válido aparece no meio, antes de outro par**

`4 + 2 = 6` nos índices `(0, 4)` e `5 + 1 = 6` nos índices `(1, 2)`. O menor segundo índice é 2.

```text
5
4 5 1 3 2
6
```

```text
1 2
```

**Caso 3. Valores negativos**

`-2 + 10 = 8` nos índices `(2, 1)`, impressos em ordem crescente de índice: `1 2`.

```text
4
-5 10 -2 3
8
```

```text
1 2
```

**Caso 4. Nenhum par**

```text
3
1 2 3
10
```

```text
IMPOSSIVEL
```

**Caso 5. O mesmo valor em duas posições, e zeros**

Dois quatros somam 8. Três zeros: o menor par que soma 0 é `(0, 1)`.

```text
2
4 4
8
```

```text
0 1
```

```text
4
0 0 0 5
0
```

```text
0 1
```

Um único elemento igual à metade do alvo não pode ser usado duas vezes. `5` sozinho com alvo `10` cai em `IMPOSSIVEL` se não houver outro `5`.
