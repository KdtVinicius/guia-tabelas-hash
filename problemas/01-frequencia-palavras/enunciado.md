# Frequência de palavras

[Guia de estudos](../../docs/guia-de-estudos.md) · [Aplicações](../../docs/07-aplicacoes-praticas.md) · Solução: [Main.java](Main.java)

## Título

Frequência de palavras em uma conversa.

## Dificuldade

Fácil/intermediário.

## Enunciado

Uma plataforma de mensagens quer analisar o conteúdo de uma conversa. Dada uma sequência de palavras, determine quantas vezes cada palavra aparece.

A comparação ignora a diferença entre letras maiúsculas e minúsculas: `Java`, `java` e `JAVA` são a mesma palavra. Na saída, imprima a grafia da **primeira** ocorrência.

Ao final, apresente cada palavra distinta e sua frequência, em ordem alfabética da forma minúscula (a ordem de `a` a `z`, sem considerar acentos, porque as palavras deste problema usam o alfabeto básico).

## Contextualização

Contar itens por chave é um uso direto de tabela hash. A chave é a palavra normalizada e o valor é o contador. Procurar a palavra em uma lista a cada ocorrência repetiria trabalho proporcional ao número de palavras distintas já vistas.

## Entrada

A primeira linha contém um inteiro `N`, a quantidade de palavras. Em seguida vêm `N` palavras, separadas por espaço ou quebra de linha.

```text
8
Java
Python
Java
C
Python
Java
PHP
C
```

## Saída

Uma linha por palavra distinta, no formato `palavra: frequência`, em ordem alfabética da forma minúscula. Não imprima texto extra.

```text
C: 2
Java: 3
PHP: 1
Python: 2
```

## Restrições

- `1 <= N <= 100000`
- Cada palavra tem no máximo 30 caracteres e não contém espaço.
- A comparação não diferencia maiúsculas e minúsculas.

## Explicação do exemplo

| Palavra lida | Chave | Contagem depois da leitura |
|---|---|---|
| Java | java | 1 |
| Python | python | 1 |
| Java | java | 2 |
| C | c | 1 |
| Python | python | 2 |
| Java | java | 3 |
| PHP | php | 1 |
| C | c | 2 |

A primeira grafia de cada chave é `Java`, `Python`, `C` e `PHP`. Ordenando as chaves `c`, `java`, `php`, `python`, a saída fica na ordem do exemplo. `C` aparece antes de `Java` porque `c` vem antes de `java`, mesmo que a letra impressa seja maiúscula.

## Estratégia

Use um `HashMap<String, Integer>`. Converta a palavra com `toLowerCase(Locale.ROOT)` antes de contar. `Locale.ROOT` evita regras de caixa que dependem do idioma do computador.

`getOrDefault(chave, 0)` devolve o contador atual ou zero se a palavra ainda não entrou no mapa. Some 1 e grave com `put`. O método `merge(chave, 1, Integer::sum)` faz esse incremento em um passo; a solução deste repositório usa `merge`.

Guarde também a primeira grafia de cada chave (`putIfAbsent`) para imprimir `Java` e não `java`.

O `HashMap` não promete ordem. Copie as chaves para uma lista e ordene com `compareTo` sobre a forma minúscula antes de imprimir.

Para `N` até 100.000, leia com `BufferedReader` e `StringTokenizer`, não com `Scanner` palavra a palavra sem buffer grande.

## Complexidade

- Tempo: `O(n)` atualizações no mapa, no caso médio, mais `O(u log u)` para ordenar `u` chaves distintas. Como `u <= n` e cada palavra tem tamanho limitado, o limite prático cabe em `N = 100000`.
- Espaço: `O(u)` para o mapa e a lista de chaves.

## Como executar

Na pasta deste problema, com o JDK 21:

```bash
javac -encoding UTF-8 Main.java
java Main
```

Digite a entrada e encerre o fluxo (no terminal, Ctrl+Z e Enter no Windows, Ctrl+D no Linux e no macOS).

## Casos de teste adicionais

**Caso 1. Maiúsculas e minúsculas misturadas**

```text
4
Java
java
JAVA
python
```

```text
Java: 3
python: 1
```

**Caso 2. Uma palavra**

```text
1
Hash
```

```text
Hash: 1
```

**Caso 3. A mesma palavra em três grafias**

```text
3
Aa
aa
AA
```

```text
Aa: 3
```

**Caso 4. Ordem alfabética diferente da ordem de chegada**

```text
3
zebra
apple
mango
```

```text
apple: 1
mango: 1
zebra: 1
```

**Caso 5. Letras repetidas, com a segunda grafia chegando depois**

```text
5
b
a
b
A
c
```

```text
a: 2
b: 2
c: 1
```

A chave `a` aparece como `a` e depois como `A`. A grafia impressa é a primeira, `a`, e a contagem junta as duas.
