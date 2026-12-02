# Guia de estudos: tabelas hash

Este guia organiza o material do repositório em uma sequência para quem está vendo tabelas hash pela primeira vez. Cada etapa usa a anterior. Os textos ficam em [`docs/`](../docs) e os programas em [`exemplos/`](../exemplos) e [`problemas/`](../problemas).

## Como estudar

1. Leia um capítulo.
2. Refaça os cálculos numéricos no papel, sem olhar a resposta.
3. Execute o programa Java indicado.
4. Só então passe para o capítulo seguinte.

Não é necessário decorar fórmulas na primeira leitura. O objetivo é conseguir explicar, com um exemplo pequeno, onde um dado vai parar e como ele é encontrado depois.

## Roteiro

| Ordem | Leitura | O que você deve saber ao terminar | Prática |
|---|---|---|---|
| 1 | [Introdução](01-introducao.md) | O que é uma estrutura de dados e quando a busca rápida por chave importa | Invente um cadastro de 6 pessoas e compare "varrer a lista" com "ir direto pela chave" |
| 2 | [Funcionamento](02-funcionamento.md) | Chave, valor, índice e a função `h(k) = k % 10` | Recalcule os índices de 101, 205, 307 e 412 |
| 3 | [Colisões](03-colisoes.md) | Por que 15, 25 e 35 caem no mesmo lugar e como resolver isso | Desenhe o encadeamento e uma sondagem linear |
| 4 | [Fator de carga](04-fator-de-carga.md) | O que significa `α = n/m` e por que o redimensionamento recalcula índices | Simule uma tabela de 10 posições passando do limite 0,7 |
| 5 | [Complexidade](05-complexidade.md) | Caso médio `O(1)`, pior caso `O(n)` e a comparação com lista e árvore | Explique um caso em que a tabela vira uma lista |
| 6 | [Tabelas hash em Java](06-tabelas-hash-java.md) | `HashMap`, `HashSet`, `LinkedHashMap`, `Hashtable`, `hashCode` e `equals` | Execute os exemplos de [`exemplos/`](../exemplos) |
| 7 | [Aplicações](07-aplicacoes-praticas.md) | Onde hashing aparece em sistemas reais | Escolha uma aplicação e diga qual é a chave |
| 8 | Exercícios | Modelar o problema e estimar a complexidade antes de codar | [`problemas/`](../problemas) |

As fontes usadas no material estão em [Referências](referencias.md).

## Programas para executar junto com a leitura

No capítulo de Java, execute, a partir da raiz do repositório:

```bash
javac -encoding UTF-8 exemplos/hashmap/CadastroProdutos.java
java -cp exemplos/hashmap CadastroProdutos

javac -encoding UTF-8 exemplos/hashmap/FrequenciaPalavras.java
java -cp exemplos/hashmap FrequenciaPalavras

javac -encoding UTF-8 exemplos/hashset/ElementosUnicos.java
java -cp exemplos/hashset ElementosUnicos

javac -encoding UTF-8 exemplos/hashmap/ComparacaoMapas.java
java -cp exemplos/hashmap ComparacaoMapas

javac -encoding UTF-8 exemplos/hashmap/ContratoHashCodeEquals.java
java -cp exemplos/hashmap ContratoHashCodeEquals

javac -encoding UTF-8 exemplos/implementacao-propria/TabelaHash.java
java -cp exemplos/implementacao-propria TabelaHash
```

`TabelaHash` é a implementação didática com encadeamento separado. Ela ajuda a ver a colisão de 15, 25 e 35, que o `HashMap` esconde dentro da biblioteca.

## Exercícios

Faça nesta ordem. Cada enunciado é independente e traz a estratégia depois dos exemplos, para você poder tentar antes de ler a solução.

| # | Problema | Ideia central |
|---|---|---|
| 1 | [Frequência de palavras](../problemas/01-frequencia-palavras/enunciado.md) | Contar ocorrências e ordenar as chaves |
| 2 | [Soma de pares](../problemas/02-soma-de-pares/enunciado.md) | Guardar o valor já visto e o menor índice |
| 3 | [Subarrays com soma K](../problemas/03-subarrays-soma-k/enunciado.md) | Soma de prefixos + frequência no mapa |
| 4 | [Anagramas](../problemas/04-agrupamento-anagramas/enunciado.md) | A palavra ordenada vira a chave do grupo |
| 5 | [Histórico de compras](../problemas/05-historico-compras/enunciado.md) | Cadastro e consulta por identificador |

Os resultados obtidos ao compilar e executar estes programas estão em [Casos de teste](../testes/casos-de-teste.md).

## Checklist de fechamento

- Consigo calcular `h(k) = k % 10` e desenhar a tabela.
- Consigo mostrar uma colisão e resolver com lista encadeada.
- Consigo explicar fator de carga, redimensionamento e rehashing com um exemplo de 10 posições.
- Consigo dizer por que a ordem do `HashMap` não faz parte do contrato da classe.
- Consigo dizer por que `equals` e `hashCode` precisam ser consistentes.
- Consigo resolver a contagem de subarrays de soma K em tempo proporcional a `n`, e explicar por que a força bruta quadrática não atende `n = 200000`.
