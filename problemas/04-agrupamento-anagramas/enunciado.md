# Agrupamento de anagramas

[Guia de estudos](../../docs/guia-de-estudos.md) · [Aplicações](../../docs/07-aplicacoes-praticas.md) · Solução: [Main.java](Main.java)

## Título

Agrupar palavras que são anagramas.

## Dificuldade

Intermediário.

## Enunciado

Uma aplicação quer agrupar palavras que são anagramas entre si. Duas palavras são anagramas quando possuem exatamente as mesmas letras, com a mesma quantidade de cada letra, em qualquer ordem. `roma` e `amor` são anagramas. `carro` e `arco` não são: a primeira tem dois `r`.

Dada uma lista de palavras, agrupe as que pertencem ao mesmo conjunto de anagramas.

Em cada grupo, as palavras saem em ordem alfabética. Os grupos também saem em ordem alfabética: compare a primeira palavra de cada grupo já ordenado; se empatar, compare a seguinte, e assim por diante.

Palavras repetidas na entrada aparecem repetidas na saída.

## Contextualização

A tabela hash agrupa depressa quando a chave dos anagramas é a mesma. A palavra original não serve como chave, porque `roma` e `amor` são textos diferentes. A palavra com as letras ordenadas serve: as duas viram `amor`.

## Entrada

A primeira linha contém `N`. Cada uma das `N` linhas seguintes contém uma palavra em letras minúsculas.

```text
6
roma
amor
carro
arco
ramo
cora
```

## Saída

Um grupo por linha. As palavras do grupo são separadas por um espaço. Não há espaço no fim da linha e não há linha em branco extra.

```text
amor ramo roma
arco cora
carro
```

## Restrições

- `1 <= N <= 100000`
- Cada palavra tem de 1 a 20 letras minúsculas de `a` a `z`.

## Explicação do exemplo

| Palavra | Letras ordenadas |
|---|---|
| roma | amor |
| amor | amor |
| carro | acorr |
| arco | acor |
| ramo | amor |
| cora | acor |

Grupos, já com as palavras ordenadas:

- `amor`, `ramo`, `roma`
- `arco`, `cora`
- `carro`

A ordem dos grupos segue a primeira palavra: `amor` < `arco` < `carro`.

## Estratégia

Para cada palavra, copie os caracteres para um vetor, ordene o vetor e use a string resultante como chave de um `HashMap<String, List<String>>`. O valor é a lista das palavras originais daquele anagrama.

`computeIfAbsent` cria a lista na primeira vez que a chave aparece.

Depois, ordene cada lista com `Collections.sort` ou `List.sort`. Ordene a lista de grupos comparando as palavras já ordenadas. Imprima com `String.join(" ", grupo)`, que não deixa espaço sobrando.

A ordem de iteração do `HashMap` não pode definir a saída. Toda a ordenação da impressão é feita nas listas, fora do mapa.

## Complexidade

Cada palavra tem no máximo 20 letras. Ordenar as letras custa tempo constante na prática, limitado por `20 log 20`.

- Tempo: `O(n · L log L)` para montar as chaves, com `L <= 20`, mais `O(n log n)` para ordenar palavras e grupos no fim. Para o limite do problema, isso fica confortável.
- Espaço: `O(n · L)` para guardar as palavras e as chaves.

## Como executar

```bash
javac -encoding UTF-8 Main.java
java Main
```

## Casos de teste adicionais

**Caso 1. A mesma palavra duas vezes no grupo**

```text
3
abc
bca
abc
```

```text
abc abc bca
```

**Caso 2. Uma palavra só**

```text
1
solo
```

```text
solo
```

**Caso 3. Nenhum anagrama entre palavras diferentes**

```text
3
abc
def
xyz
```

```text
abc
def
xyz
```

**Caso 4. Três anagramas e uma palavra de fora**

```text
4
ola
alo
lao
oi
```

```text
alo lao ola
oi
```

**Caso 5. Grupos de tamanhos diferentes, em ordem alfabética**

`a` fica sozinho, `ab` com `ba`, e `b` sozinho.

```text
4
b
a
ab
ba
```

```text
a
ab ba
b
```
