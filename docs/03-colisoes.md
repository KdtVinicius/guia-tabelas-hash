# 3. Colisões

[Anterior: Funcionamento](02-funcionamento.md) · [Guia](guia-de-estudos.md) · Próximo: [Fator de carga](04-fator-de-carga.md)

## O que é uma colisão

Há colisão quando duas chaves diferentes produzem o mesmo índice. As duas querem a mesma posição do vetor, mas uma posição só tem um endereço. A tabela precisa de uma regra extra para guardar as duas.

Com a função didática `h(k) = k % 10`:

```text
h(15) = 15 % 10 = 5
h(25) = 25 % 10 = 5
h(35) = 35 % 10 = 5
```

15, 25 e 35 são chaves distintas e caem todas no índice 5. Se a implementação apenas fizesse `vetor[5] = valor`, a segunda inserção apagaria a primeira.

O programa [`TabelaHash.java`](../exemplos/implementacao-propria/TabelaHash.java) insere exatamente essas três chaves em uma tabela de capacidade 10 e mostra as três na lista do índice 5.

## Por que colisões são inevitáveis

Uma tabela finita tem `m` posições. O conjunto de chaves possíveis é muito maior: qualquer `int` do Java, qualquer CPF, qualquer palavra. Se existem mais chaves possíveis do que posições, pelo princípio da casa dos pombos pelo menos duas chaves compartilham um índice.

Mesmo quando a quantidade de chaves **já inseridas** é menor que `m`, colisões acontecem, porque a função não conhece o futuro e não reserva uma posição exclusiva para cada chave do universo. No exemplo, a tabela tem 10 lugares e só 3 chaves, e mesmo assim há colisão.

Dá para reduzir colisões com uma função que espalhe melhor e com uma tabela que não fique cheia demais. Não dá para prometê-las ausentes. Toda implementação real inclui uma estratégia de colisão.

Há duas famílias principais.

## Encadeamento separado

No encadeamento separado (*separate chaining*), cada posição do vetor guarda uma lista encadeada. A função hash escolhe a lista. A chave entra nessa lista, junto com as outras que calcularam o mesmo índice.

### Funcionamento

1. Calcular `indice = floorMod(chave, capacidade)`.
2. Ir até a lista `baldes[indice]`.
3. Na inserção, percorrer a lista. Se a chave já existe, atualizar o valor. Caso contrário, acrescentar um novo nó no fim.
4. Na busca, percorrer só essa lista até achar a chave ou chegar ao fim.
5. Na remoção, retirar o nó daquela lista.

As listas das outras posições não são percorridas.

### Representação

Depois de inserir 15, 25 e 35, nesta ordem, em uma tabela de 10 posições:

```text
0 -> vazia
1 -> vazia
2 -> vazia
3 -> vazia
4 -> vazia
5 -> [15] -> [25] -> [35] -> null
6 -> vazia
7 -> vazia
8 -> vazia
9 -> vazia
```

A busca de 35 calcula o índice 5 e percorre três nós. A busca de 99 também calcula um índice e percorre apenas a lista daquele índice. Se a lista estiver vazia, a resposta é imediata.

### Vantagens

- A tabela continua aceitando inserções mesmo quando uma lista cresce. Não existe "tabela cheia" no mesmo sentido do endereçamento aberto.
- A remoção é local: tira-se o nó da lista, sem precisar preencher buracos no vetor.
- A implementação fica próxima do desenho de um vetor de listas. É a estratégia de [`TabelaHash.java`](../exemplos/implementacao-propria/TabelaHash.java).

### Desvantagens

- Cada nó da lista guarda ponteiros, então há memória extra além do vetor.
- Se a função hash concentrar muitas chaves na mesma lista, a busca naquela lista vira uma busca em lista encadeada.
- Os nós ficam espalhados na memória, o que é menos amigável para o cache do processador do que um vetor contínuo.

### Complexidade

Seja `n` a quantidade de chaves e `m` a capacidade do vetor. O comprimento médio das listas é o fator de carga `α = n/m`, explicado no [próximo capítulo](04-fator-de-carga.md).

| Situação | Tempo de busca |
|---|---|
| Caso médio, com as chaves bem espalhadas | `O(1 + α)`. Se `α` fica limitado por uma constante, isso é `O(1)` |
| Pior caso, com as `n` chaves na mesma lista | `O(n)` |

Inserção, remoção e atualização seguem o mesmo padrão, porque todas localizam a chave na lista do índice.

## Endereçamento aberto

No endereçamento aberto (*open addressing*), o par fica **dentro do próprio vetor**. Não há lista pendurada na posição. Se `h(k)` estiver ocupada por outra chave, a tabela sonda outras posições segundo uma regra, até achar uma livre.

A chave 15 ocupa o índice 5. A chave 25 também calcula 5, vê que está ocupado e experimenta outra posição. O nome "aberto" indica que a posição final pode não ser a primeira calculada.

A busca repete a mesma sequência de sondas. Ela para em três situações: achou a chave, achou uma posição nunca ocupada, ou deu a volta na tabela inteira.

A tabela pode ficar cheia. Quando todas as posições estão ocupadas, não há onde sondar. Por isso o endereçamento aberto exige fator de carga menor que 1 e, na prática, bem menor.

### Vantagens e desvantagens

**Vantagens**

- Os pares ficam no vetor, sem um nó extra por elemento.
- A memória é contínua, o que favorece o cache quando a sondagem anda por posições vizinhas.

**Desvantagens**

- A lógica de remoção é mais delicada. Apagar um elemento "de verdade" e deixar a posição vazia pode interromper a busca de outra chave que tenha sondado por cima daquele buraco. As implementações marcam a posição como excluída (*tombstone*) ou reorganizam a sequência.
- O desempenho cai forte quando a tabela enche, porque as sondagens ficam longas.
- A escolha da próxima posição precisa garantir que a sondagem visite posições ainda livres.

## Sondagem linear

A primeira tentativa é `h(k)`. Se estiver ocupada, olha a próxima casa, depois a seguinte, voltando ao início pelo módulo:

```text
h(k, i) = (h(k) + i) mod m
```

`i` é o número da tentativa e vale 0, 1, 2, ..., `m - 1`. `m` é a capacidade.

Com `h(k) = k % 10` e `m = 10`, a inserção de 15, 25, 35 e 45 acontece assim:

| Chave | Tentativas | Posição escolhida |
|---|---|---|
| 15 | `(5 + 0) % 10 = 5` livre | 5 |
| 25 | 5 ocupado; `(5 + 1) % 10 = 6` livre | 6 |
| 35 | 5 e 6 ocupados; `(5 + 2) % 10 = 7` livre | 7 |
| 45 | 5, 6 e 7 ocupados; `(5 + 3) % 10 = 8` livre | 8 |

```text
índice:  0   1   2   3   4   5    6    7    8    9
         .   .   .   .   .  15   25   35   45   .
```

A busca de 35 começa no 5, vê 15, anda para 6, vê 25, anda para 7 e encontra 35.

### Agrupamento primário

A sondagem linear forma blocos de casas ocupadas lado a lado. Uma nova chave cujo índice caia em qualquer ponto do bloco percorre o bloco inteiro e alonga o bloco ainda mais. Esse efeito se chama **agrupamento primário** (*primary clustering*). No desenho acima, o bloco `[15, 25, 35, 45]` faz com que qualquer chave terminada em 5, 6, 7 ou 8 caminhe até o fim do bloco.

## Sondagem quadrática

Em vez de andar de um em um, o salto cresce com o quadrado da tentativa:

```text
h(k, i) = (h(k) + i²) mod m
```

Esta é a forma comum de ensino, com constantes 0 para o termo linear e 1 para o termo quadrático. A forma geral é `(h(k) + c1·i + c2·i²) mod m`, com `c2 ≠ 0`.

As mesmas chaves, com `m = 10`:

| Chave | Tentativas | Posição |
|---|---|---|
| 15 | `(5 + 0) % 10 = 5` | 5 |
| 25 | `(5 + 1) % 10 = 6` | 6 |
| 35 | 6 ocupado; `(5 + 4) % 10 = 9` | 9 |
| 45 | 6 e 9 ocupados; `(5 + 9) % 10 = 4` | 4 |

```text
índice:  0   1   2   3   4    5    6    7   8   9
         .   .   .   .  45   15   25   .   .  35
```

35 não ficou ao lado de 25. O bloco contínuo da sondagem linear não se formou.

### Agrupamento secundário

Chaves com o **mesmo** `h(k)` seguem exatamente a mesma sequência de saltos. Se muitas chaves começam no índice 5, todas experimentam 5, depois 6, depois 9, depois 4. Esse fenômeno é o **agrupamento secundário** (*secondary clustering*). Ele é mais brando que o primário, porque chaves com hash inicial diferente seguem sequências diferentes.

Um cuidado: com capacidade composta, como 10, a sequência quadrática pode não visitar todas as posições. Capacidades primas, junto com constantes bem escolhidas, são usadas justamente para a sondagem cobrir a tabela. O exemplo com `m = 10` serve para ver a conta, não como receita de tabela de produção.

## Hashing duplo

A sondagem linear usa sempre o passo 1. A quadrática usa um passo que depende só de `i` e do hash inicial. No hashing duplo, o passo depende de uma **segunda função hash** da chave:

```text
h(k, i) = (h1(k) + i · h2(k)) mod m
```

`h2(k)` precisa ser diferente de zero. Se for zero, a sonda não anda. Também é importante que o passo e a capacidade sejam primos entre si, para a sequência visitar todas as posições antes de repetir. Uma construção clássica, quando `m` é primo, é escolher `h2` com resultado entre 1 e `m - 1`.

No exemplo didático, `m = 10` não é primo. Ainda assim a conta ilustra a ideia, com

```text
h1(k) = k % 10
h2(k) = 1 + (k % 7)
```

`h2` vale de 1 a 7.

| Chave | h1 | h2 | Posição |
|---|---|---|---|
| 15 | 5 | `1 + (15 % 7) = 2` | 5 está livre |
| 25 | 5 | `1 + (25 % 7) = 5` | 5 ocupado; `(5 + 5) % 10 = 0` |
| 35 | 5 | `1 + (35 % 7) = 1` | 5 ocupado; `(5 + 1) % 10 = 6` |
| 45 | 5 | `1 + (45 % 7) = 4` | 5 ocupado; `(5 + 4) % 10 = 9` |

```text
índice:  0    1   2   3   4   5    6    7   8   9
         25   .   .   .   .  15   35   .   .  45
```

As quatro chaves começam no índice 5 e, a partir daí, cada uma anda com um passo próprio. Duas chaves diferentes raramente seguem a mesma trilha inteira, então hashing duplo reduz tanto o agrupamento primário quanto o secundário. O custo é calcular duas funções e escolher `h2` com cuidado.

## Qual estratégia este repositório implementa

[`TabelaHash.java`](../exemplos/implementacao-propria/TabelaHash.java) usa encadeamento separado com `LinkedList`. A função é `Math.floorMod(chave, capacidade)`. A inserção não duplica chave: se a chave já está na lista, o valor é substituído.

O `HashMap` do Java também nasce do encadeamento em baldes. A documentação e os detalhes de `hashCode` estão em [Tabelas hash em Java](06-tabelas-hash-java.md). O tamanho desses baldes, e a decisão de aumentar a tabela, dependem do [fator de carga](04-fator-de-carga.md).
