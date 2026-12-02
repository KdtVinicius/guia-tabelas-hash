# 4. Fator de carga e redimensionamento

[Anterior: Colisões](03-colisoes.md) · [Guia](guia-de-estudos.md) · Próximo: [Complexidade](05-complexidade.md)

## Fator de carga

O fator de carga mede o quanto a tabela está ocupada. A fórmula é

```text
α = n / m
```

| Símbolo | Significado |
|---|---|
| `α` | Fator de carga |
| `n` | Quantidade de chaves armazenadas |
| `m` | Capacidade, isto é, a quantidade de posições do vetor |

Em uma tabela de 10 posições com 4 chaves, `α = 4/10 = 0,4`. Há 0,4 elemento por posição, em média.

No encadeamento separado, `α` é o comprimento médio das listas. `α = 0,4` significa listas curtas. `α = 8` significa que, em média, cada busca percorre 8 nós: a tabela ainda funciona, mas já se parece com um punhado de listas.

No endereçamento aberto, `α` precisa ficar abaixo de 1, porque cada chave ocupa uma casa do próprio vetor. Com `α` perto de 1, as sondagens atravessam longas sequências ocupadas.

## Relação com as colisões

Colisão é duas chaves no mesmo índice. Fator de carga alto torna isso frequente, mesmo com uma função decente: há muitas chaves para poucas posições.

Fator de carga baixo reduz o comprimento médio das listas e o tamanho médio das sondagens. O outro lado é memória: uma tabela de capacidade 1.000.000 para guardar 10 chaves tem `α` minúsculo e desperdiça o vetor. O valor usado como compromisso pelo `HashMap` do Java está na documentação oficial: o fator de carga padrão é **0,75**. Quando o número de entradas passa de `0,75 × capacidade`, o `HashMap` reconstrói a tabela com cerca do dobro de baldes. A capacidade inicial padrão é 16.

## Redimensionamento

Redimensionar é criar um vetor maior e transferir os elementos para ele. A política mais comum é dobrar a capacidade. Dobrar faz com que as ampliações fiquem cada vez mais raras em relação à quantidade de inserções.

Uma política didática, usada no exemplo numérico abaixo:

```text
se (n + 1) / m > 0,7, dobrar m antes de inserir
```

O limite 0,7 é uma escolha deste exemplo, para a conta aparecer cedo em uma tabela de 10 posições. Não é o padrão do `HashMap`.

## Exemplo: tabela de 10 posições que cresce

Capacidade inicial `m = 10`. Função `h(k) = k % m`. Limite de `α`: 0,7.

Inserimos, nesta ordem, 11, 22, 33, 44, 55, 66, 77 e 88. Enquanto `m = 10`, os índices são o último dígito:

```text
depois de 7 inserções, n = 7, α = 0,7

índice:  0   1    2    3    4    5    6    7    8   9
         .   11   22   33   44   55   66   77   .   .
```

A oitava inserção faria `(7 + 1) / 10 = 0,8`, que ultrapassa 0,7. Antes de guardar 88, a tabela dobra para `m = 20`.

## Rehashing: por que os índices são recalculados

A função depende de `m`. Mudou a capacidade, mudou o resultado de `h(k)`.

| Chave | Índice com m = 10 (`k % 10`) | Índice com m = 20 (`k % 20`) |
|---|---|---|
| 11 | 1 | 11 |
| 22 | 2 | 2 |
| 33 | 3 | 13 |
| 44 | 4 | 4 |
| 55 | 5 | 15 |
| 66 | 6 | 6 |
| 77 | 7 | 17 |
| 88 | ainda não inserido | 8 |

Esse recálculo de todas as chaves na tabela nova se chama **rehashing**.

Copiar o vetor antigo para a esquerda de um vetor maior, sem recalcular, quebra a busca. A chave 11 ficaria parada no índice 1. A busca, já usando `m = 20`, calcularia `11 % 20 = 11`, olharia a posição 11 e concluiria que 11 não existe. O dado estaria na tabela e a consulta não o acharia.

Depois do rehashing e da inserção de 88:

```text
m = 20, n = 8, α = 8/20 = 0,4

índice  2: 22
índice  4: 44
índice  6: 66
índice  8: 88
índice 11: 11
índice 13: 33
índice 15: 55
índice 17: 77
demais posições: vazias
```

As listas, se houvesse colisão, também seriam redistribuídas. Uma chave não "herda" o índice antigo.

## Custo de uma operação e custo amortizado

Uma inserção comum, sem ampliar a tabela, calcula o hash e mexe em uma lista curta ou em uma sondagem curta. Esse é o custo de **uma** operação.

A inserção que dispara o redimensionamento é diferente: ela percorre as `n` chaves já guardadas e recalcula cada índice. Naquele momento o custo é proporcional a `n`.

O custo **amortizado** olha uma sequência inteira, não uma operação isolada. Com a capacidade dobrando a cada ampliação, as cópias custam algo como `10 + 20 + 40 + ...` elementos. Essa soma fica abaixo do dobro do tamanho final. Distribuindo o trabalho entre todas as inserções da sequência, cada inserção paga um custo médio constante pelo redimensionamento, além do próprio hash.

Por isso se diz que a inserção em uma tabela hash dinâmica é `O(1)` amortizada no caso médio: a ampliação cara existe, e acontece pouco. Uma única inserção ainda pode ser `O(n)` quando coincide com o rehashing, ou quando a chave cai em uma lista que já contém todos os elementos. A tabela de complexidades está em [Complexidade](05-complexidade.md).
