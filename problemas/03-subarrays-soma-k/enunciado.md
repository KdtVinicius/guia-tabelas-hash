# Subarrays com soma K

[Guia de estudos](../../docs/guia-de-estudos.md) · [Aplicações](../../docs/07-aplicacoes-praticas.md) · Solução: [Main.java](Main.java)

## Título

Quantidade de subarrays contínuos com soma K.

## Dificuldade

Intermediário. Este é o exercício central do conjunto: a tabela hash não guarda o vetor, guarda frequências de somas de prefixo.

## Enunciado

Dado um vetor de inteiros e um valor `K`, determine quantos subarrays contínuos têm soma exatamente igual a `K`.

Um subarray é uma sequência contínua do vetor original. `[1, 2]` formado pelos índices 0 e 1 é um subarray. `[1, 1]`, pulando o elemento do meio, não é.

Subarrays que ocupam posições diferentes contam separado, mesmo quando os números coincidem.

## Contextualização

Fixar o início e o fim e somar o trecho examina cerca de `n² / 2` pares. Com `n = 200000`, são cerca de `2 · 10^10` somas, muito além do que um corretor automático aceita. A soma de prefixos transforma "a soma deste trecho vale K?" em uma subtração, e o `HashMap` responde quantos prefixos anteriores fecham essa conta.

## Entrada

A primeira linha contém `N` e `K`. A segunda contém os `N` inteiros do vetor.

```text
5 3
1 2 1 2 1
```

## Saída

Um único inteiro: a quantidade de subarrays. Não imprima texto extra.

```text
4
```

## Restrições

- `1 <= N <= 200000`
- `-10^9 <= A[i] <= 10^9`
- `-10^12 <= K <= 10^12`

A soma de um prefixo pode chegar perto de `n · 10^9`, e a quantidade de subarrays pode chegar a `n(n+1)/2`. Os dois valores cabem em `long` e não cabem em `int` de 32 bits. Use `long` na soma e na resposta.

## Explicação do exemplo

O vetor é `[1, 2, 1, 2, 1]` e `K = 3`. Há quatro subarrays:

| Índices | Elementos | Soma |
|---|---|---|
| 0–1 | `[1, 2]` | 3 |
| 1–2 | `[2, 1]` | 3 |
| 2–3 | `[1, 2]` | 3 |
| 3–4 | `[2, 1]` | 3 |

Os prefixos são `1, 3, 4, 6, 7`. Cada vez que um prefixo atual menos `K` já apareceu, há um trecho com soma `K`. O prefixo `0`, de um vetor vazio antes do início, conta como uma ocorrência: é ele que reconhece um subarray começando no índice 0.

## Estratégia

Defina `prefixo[i]` como `A[0] + ... + A[i]`. A soma do índice `esq` até o índice `dir` é

```text
prefixo[dir] - prefixo[esq - 1] = K
```

com `prefixo[-1] = 0`. Isolando o prefixo anterior:

```text
prefixo[esq - 1] = prefixo[dir] - K
```

Percorra o vetor uma vez, mantendo o prefixo atual. Um `HashMap<Long, Long>` guarda quantas vezes cada soma de prefixo já foi vista. Inicialize o mapa com a soma `0` aparecendo uma vez. Para cada posição:

```java
prefixo += elemento;
resposta += frequencia.getOrDefault(prefixo - K, 0L);
frequencia.merge(prefixo, 1L, Long::sum);
```

A consulta acontece antes de registrar o prefixo atual, para um elemento não formar par com ele mesmo de um jeito que conte um trecho vazio.

### Por que a força bruta não serve aqui

Dois laços, o externo no início e o interno no fim, já são `O(n²)` mesmo que a soma do trecho seja atualizada em `O(1)` com uma variável acumulada. Para `n = 200000`, `n²` é `4 · 10^10` operações. A solução com prefixo e mapa faz uma consulta e uma atualização por elemento: tempo esperado `O(n)` e espaço `O(n)`.

## Complexidade

- Tempo esperado: `O(n)`.
- Pior caso do `HashMap`: `O(n²)`, se as somas colidirem todas no mesmo balde. Não é o comportamento esperado com as chaves `Long` deste problema.
- Espaço: `O(n)` no mapa de prefixos.

## Como executar

```bash
javac -encoding UTF-8 Main.java
java Main
```

## Casos de teste adicionais

**Caso 1. Três uns e soma 2**

`[1, 1]` nos índices 0–1 e `[1, 1]` nos índices 1–2. O vetor inteiro soma 3.

```text
3 2
1 1 1
```

```text
2
```

**Caso 2. Soma zero, com negativo**

`[1, -1]`, `[1, -1, 0]` e `[0]`.

```text
3 0
1 -1 0
```

```text
3
```

**Caso 3. Alvo negativo**

Só `[-2, -3]` soma `-5`.

```text
4 -5
-1 -2 -3 -4
```

```text
1
```

**Caso 4. Um elemento, acerta e erra**

```text
1 5
5
```

```text
1
```

```text
1 5
4
```

```text
0
```

**Caso 5. Todos os subarrays servem, e inteiros grandes que se anulam**

Quatro zeros: qualquer subarray soma 0. São `4 · 5 / 2 = 10` subarrays.

```text
4 0
0 0 0 0
```

```text
10
```

`10^9` e seu oposto produzem os trechos `[10^9, -10^9]`, `[10^9, -10^9, 0]` e `[0]`. A soma intermediária não pode ser feita em `int`.

```text
3 0
1000000000 -1000000000 0
```

```text
3
```
