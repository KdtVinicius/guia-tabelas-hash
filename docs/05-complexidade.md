# 5. Complexidade

[Anterior: Fator de carga](04-fator-de-carga.md) · [Guia](guia-de-estudos.md) · Próximo: [Tabelas hash em Java](06-tabelas-hash-java.md)

## Notação Big O, em uma página

Big O descreve como o trabalho cresce quando a quantidade de dados cresce. `n` é essa quantidade.

| Notação | Leitura prática |
|---|---|
| `O(1)` | O trabalho fica limitado por uma constante. Passar de 1.000 para 1.000.000 elementos não muda a quantidade de passos dessa operação |
| `O(log n)` | O trabalho cresce devagar. Dobrar `n` soma um punhado fixo de passos, como descer uma árvore balanceada |
| `O(n)` | O trabalho é proporcional a `n`. O dobro de dados, o dobro de passos |
| `O(n²)` | O trabalho cresce com o quadrado. De 1.000 para 2.000 elementos, cerca de quatro vezes mais passos |

A notação ignora constantes e detalhes de implementação. Ela compara estratégias. "Esta busca é `O(n)`" significa que, no cenário considerado, o algoritmo pode precisar olhar uma quantidade de elementos proporcional ao tamanho da coleção.

Há três cenários usados neste texto:

- **melhor caso**, o caminho mais curto;
- **caso médio**, o comportamento esperado com uma função hash que espalha as chaves e com fator de carga controlado;
- **pior caso**, o caminho mais longo que a estratégia ainda permite.

## Operações da tabela hash

| Operação | Caso médio | Pior caso |
|---|---|---|
| Inserção | `O(1)` | `O(n)` |
| Busca | `O(1)` | `O(n)` |
| Remoção | `O(1)` | `O(n)` |
| Atualização | `O(1)` | `O(n)` |

O caso médio vale quando a função espalha as chaves e o [fator de carga](04-fator-de-carga.md) permanece limitado por uma constante. No encadeamento separado, a busca média percorre `O(1 + α)` nós. Com `α` constante, isso é `O(1)`.

No endereçamento aberto, sob a hipótese de hashing uniforme (cada chave tem igual chance de produzir qualquer sequência válida de sondagem), o número esperado de sondas em uma busca sem sucesso é no máximo `1 / (1 - α)`. O número esperado em uma busca com sucesso é no máximo `(1/α) · ln(1 / (1 - α))`, supondo também que não houve remoções e que cada chave presente tem a mesma chance de ser procurada. Esses limites vêm da análise clássica de endereçamento aberto em *Introduction to Algorithms* e exigem `α < 1`. Sondagem linear não satisfaz hashing uniforme, por causa do agrupamento primário; na prática ela faz mais sondas do que esse modelo ideal quando `α` sobe.

## Por que o pior caso é `O(n)`

O pior caso do encadeamento separado é todas as `n` chaves caírem na mesma lista. A "tabela" vira uma lista encadeada, e a busca percorre os `n` nós. Isso acontece se a função hash for constante, se as chaves forem todas múltiplos da capacidade, ou se um conjunto de chaves for escolhido de propósito para colidir.

Exemplo concreto. Capacidade 10 e `h(k) = k % 10`. As chaves 5, 15, 25, 35 e 45 produzem o índice 5. Buscar 45 percorre a lista inteira daquela posição.

No endereçamento aberto, o pior caso também é percorrer uma quantidade de casas proporcional a `n`, ou à capacidade, quando a sondagem atravessa um bloco grande de posições ocupadas.

O redimensionamento de uma inserção isolada também custa `O(n)`, porque recoloca cada chave. Ao longo de uma sequência de inserções com capacidade dobrando, esse custo se dilui: é o custo amortizado visto no capítulo anterior. A tabela acima descreve uma operação, não a média de uma sequência longa de ampliações. Mesmo amortizada, a operação que cai na lista de tamanho `n` continua `O(n)`.

Estruturas de produção diminuem a chance desse pior caso com funções que misturam os bits da chave. O contrato de complexidade média continua dependendo de um `hashCode` bem distribuído. Um `hashCode` que devolve sempre o mesmo número recria o pior caso dentro do `HashMap`.

## Comparação com outras estruturas

Os tempos abaixo são os de uma busca pela chave, ou de uma inserção que mantém a estrutura válida. "Ordenada" significa que dá para percorrer as chaves da menor para a maior em tempo proporcional a `n`.

| Estrutura | Busca por chave | Inserção | Percurso em ordem |
|---|---|---|---|
| Vetor não ordenado | `O(n)` | `O(1)` no fim, se houver espaço | Não |
| Vetor ordenado | `O(log n)` por busca binária | `O(n)`, porque os elementos à direita são deslocados | Sim |
| Lista encadeada | `O(n)` | `O(1)` na cabeça | Não, a menos que a lista seja mantida ordenada, e aí achar o ponto de inserção é `O(n)` |
| Árvore de busca balanceada | `O(log n)` | `O(log n)` | Sim |
| Tabela hash | `O(1)` no caso médio | `O(1)` no caso médio | Não |

Para achar um CPF entre milhares de cadastros, a tabela hash faz menos trabalho esperado que a lista e que a árvore. A árvore devolve, em troca, ordem e um pior caso `O(log n)` previsível. A lista ganha quando a operação principal é percorrer tudo ou inserir sempre na ponta, sem busca.

## Por que a tabela hash não responde consulta ordenada nem por intervalo

A função hash espalha as chaves de propósito. Chaves consecutivas não ficam em posições consecutivas: 21 pode cair longe de 22. Não existe um eixo "à esquerda são as menores" como em uma árvore de busca.

Consequências diretas:

- Listar as chaves em ordem exige copiá-las para outra estrutura e ordenar, o que custa `O(n log n)`, ou usar um mapa que mantenha ordem à parte.
- A consulta "todas as chaves entre 100 e 200" não tem por onde começar. Qualquer índice pode guardar uma chave desse intervalo. O programa olha a tabela inteira, `O(n + m)`.
- A consulta "a menor chave" tem o mesmo problema. Hash não guarda mínimo.

Se o sistema precisa das duas coisas, busca exata rápida e intervalos, a árvore balanceada (em Java, `TreeMap`) é a estrutura adequada. Se a pergunta é sempre "existe esta chave?" ou "qual é o valor desta chave?", a tabela hash é a escolha que o restante deste material exercita. As classes prontas do Java estão no [próximo capítulo](06-tabelas-hash-java.md).
