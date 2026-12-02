# Casos de teste

Resultados obtidos ao compilar e executar o material neste ambiente. Nenhum caso abaixo foi marcado como executado sem ter sido executado.

## Ambiente

- Compilador: `javac 21.0.8`
- Runtime: OpenJDK 21.0.8, JBR-21.0.8+1-1038.68 (o `java` do IntelliJ IDEA 2025.2.1; o comando `java` não estava no `PATH`)
- Comando de compilação: `javac -encoding UTF-8 -Xlint:all`
- Data da execução: 2 de dezembro de 2026

A primeira compilação de `TabelaHash.java` emitiu um aviso `rawtypes` na criação do vetor de `LinkedList`. O construtor passou a suprimir esse aviso, que é inevitável ao criar um vetor genérico. A compilação seguinte, ainda com `-Xlint:all`, terminou sem avisos. Os outros dez arquivos `.java` compilaram sem avisos e sem erros na primeira tentativa.

Todos os exemplos terminam com `Resultado: OK` somente se as verificações internas passam. Se uma verificação falha, o processo lança `IllegalStateException` e o código de saída deixa de ser zero. Nesta rodada, todos saíram com código 0.

## Exemplos

### CadastroProdutos

Saída real, na parte final do programa:

```text
=== Cadastro de produtos ===
101 - Teclado Mecanico - R$ 249.90
205 - Mouse Optico - R$ 79.90
307 - Monitor 24 pol - R$ 899.00
Quantidade: 3
Vazio: false
Quantidade apos clear: 0
Vazio apos clear: true
Resultado: OK
```

Antes dessa listagem, o programa cadastrou os quatro produtos, consultou 205, informou que 999 não existe, atualizou o preço do mouse de 89.50 para 79.90 e removeu o 412. `containsKey`, `containsValue` e `getOrDefault` foram conferidos dentro do processo.

### FrequenciaPalavras

```text
get("ruby"): null
getOrDefault("ruby", 0): 0
--- Contagem em ordem alfabetica da chave ---
c: 2
java: 3
php: 1
python: 2
Resultado: OK
```

A sequência de entrada foi `Java`, `Python`, `Java`, `C`, `Python`, `Java`, `PHP`, `C`. O programa imprimiu o contador depois de cada palavra; os valores finais batem com a contagem acima.

### ElementosUnicos

```text
Entrada: 4(novo) 1(novo) 7(novo) 1(repetido) 4(repetido) 9(novo) 7(repetido) 3(novo)
Unicos em ordem crescente: [1, 3, 4, 7, 9]
Quantidade: 5
Vazio: false
Quantidade apos clear: 0
Vazio apos clear: true
Resultado: OK
```

Também foram conferidos `contains` de um valor ausente (2), `add` repetido devolvendo `false` e `remove` de 9.

### ComparacaoMapas

Saída observada neste JDK:

```text
=== Comparacao de mapas ===
HashMap (ordem nao garantida): a b c
LinkedHashMap: c a b
Hashtable (ordem nao garantida): b a c
HashMap aceitou chave null. Hashtable rejeitou valor null.
Resultado: OK
```

A ordem verificada pelo programa é a do `LinkedHashMap`: inserção `c`, `a`, `b`, com um segundo `put` em `c` que troca o valor para 9 e não muda a posição da chave. As ordens do `HashMap` e do `Hashtable` foram apenas impressas. Elas não fazem parte do contrato e podem ser outras em outro JDK.

### ContratoHashCodeEquals

O processo confirmou, com código de saída 0:

- duas instâncias de `Aluno` com a mesma matrícula têm o mesmo `hashCode`, e `get` devolve `9.5`;
- duas chaves com a mesma matrícula e `hashCode` 1 e 2 são `equals`, mas `get` da segunda devolve `null`;
- duas chaves com `hashCode` fixo 42 continuam distintas: a busca devolve `primeiro` e `segundo`.

### TabelaHash

Primeira impressão, logo depois de inserir 15, 25, 35 e 101:

```text
=== Colisao de 15, 25 e 35 no indice 5 ===
0 -> vazia
1 -> [101 | cento e um]
2 -> vazia
3 -> vazia
4 -> vazia
5 -> [15 | quinze] -> [25 | vinte e cinco] -> [35 | trinta e cinco]
6 -> vazia
7 -> vazia
8 -> vazia
9 -> vazia
```

Depois de atualizar 15 sem aumentar o tamanho, remover 25 e inserir -15, que também cai no índice 5 por `floorMod(-15, 10) = 5`:

```text
=== Depois de atualizar 15, remover 25 e inserir -15 ===
Quantidade: 4
5 -> [15 | quinze atualizado] -> [35 | trinta e cinco] -> [-15 | menos quinze]
Resultado: OK
```

As demais posições continuaram vazias, exceto o índice 1. Busca de 99 devolveu `null`. Remover 25 uma segunda vez devolveu `false`.

## Exercícios

A entrada de cada caso foi enviada pela entrada padrão ao `Main` da pasta. A saída foi comparada com o texto esperado, inclusive a ausência de linhas extras.

### 01 — Frequência de palavras

| Caso | Resultado |
|---|---|
| Exemplo do enunciado (`Java` 3, `Python` 2, `C` 2, `PHP` 1) | `C: 2` / `Java: 3` / `PHP: 1` / `Python: 2` |
| `Java`, `java`, `JAVA`, `python` | `Java: 3` / `python: 1` |
| Uma palavra, `Hash` | `Hash: 1` |
| `Aa`, `aa`, `AA` | `Aa: 3` |
| `zebra`, `apple`, `mango` | ordem `apple`, `mango`, `zebra` |
| `b`, `a`, `b`, `A`, `c` | `a: 2` / `b: 2` / `c: 1` |

### 02 — Soma de pares

| Caso | Entrada resumida | Saída |
|---|---|---|
| Exemplo | `2 7 11 15 3 6`, alvo 9 | `0 1` |
| Empate no segundo índice | `9 2 2 7`, alvo 9 | `1 3` |
| Par do meio antes de outro par | `4 5 1 3 2`, alvo 6 | `1 2` |
| Negativos | `-5 10 -2 3`, alvo 8 | `1 2` |
| Sem par | `1 2 3`, alvo 10 | `IMPOSSIVEL` |
| Valor repetido | `4 4`, alvo 8 | `0 1` |
| Zeros | `0 0 0 5`, alvo 0 | `0 1` |
| Metade do alvo, um só elemento útil | `5 1 8`, alvo 10 | `IMPOSSIVEL` |
| Inteiros grandes | `1000000000 -1000000000 0`, alvo 0 | `0 1` |
| Alvo negativo | `-8 2 -3`, alvo -6 | `0 1` |

Mais 300 vetores aleatórios, com tamanho de 2 a 31, valores entre -7 e 7 e alvo nesse mesmo intervalo, foram comparados com uma busca de todos os pares que aplica a mesma regra de desempate. Nenhuma divergência. O gerador usou a semente `20261202`. Esse conferidor ficou fora do repositório e repete os passos do `Main`; os casos da tabela foram executados no `Main.java` da pasta.

### 03 — Subarrays com soma K

| Caso | Saída |
|---|---|
| `1 2 1 2 1`, K = 3 | `4` |
| `1 1 1`, K = 2 | `2` |
| `1 -1 0`, K = 0 | `3` |
| `-1 -2 -3 -4`, K = -5 | `1` |
| `[5]`, K = 5 | `1` |
| `[4]`, K = 5 | `0` |
| `[5]`, K = 0 | `0` |
| quatro zeros, K = 0 | `10` |
| `1 2 3`, K = 3 | `2` |
| `1000000000 -1000000000 0`, K = 0 | `3` |

Mais 300 vetores aleatórios, com tamanho de 1 a 40, valores e `K` entre -10 e 10, foram comparados com a contagem de força bruta `O(n²)`. Nenhuma divergência. Semente `20261202`. O conferidor repete os passos do `Main` e não faz parte do repositório. Os casos da tabela, e o vetor de 200.000 posições abaixo, foram executados no `Main.java` da pasta.

O `Main` também recebeu um vetor de 200.000 posições alternando `1` e `-1`, com `K = 0`. Todo subarray de comprimento par soma 0, e há `100000 × 100000 = 10000000000` desses subarrays. A saída do programa foi `10000000000`. A passagem completa do `Main`, incluindo o envio da entrada pelo shell, levou 435 ms. Uma cópia dos mesmos passos, medida dentro da JVM, levou 11 ms. Os dois tempos estão longe de uma solução quadrática para esse `n`.

### 04 — Agrupamento de anagramas

| Caso | Saída |
|---|---|
| Exemplo `roma amor carro arco ramo cora` | `amor ramo roma` / `arco cora` / `carro` |
| `abc bca abc` | `abc abc bca` |
| `solo` | `solo` |
| `abc def xyz` | três linhas, uma palavra cada, em ordem |
| `ola alo lao oi` | `alo lao ola` / `oi` |
| `b a ab ba` | `a` / `ab ba` / `b` |

### 05 — Histórico de compras

| Caso | Saída |
|---|---|
| Exemplo com oito operações | `1001 50.00` / `NAO ENCONTRADO` / `1005 200.00` / `1002 120.50` |
| Duas consultas sem registro | `NAO ENCONTRADO` duas vezes |
| Consulta repetida de 7 com valor 1.25 | `7 1.25` duas vezes |
| Consultas antes do registro de 4 | duas ausências e depois `4 10.00` |
| Valor 0.10 | `9 0.10` |
| Valor 0.00 | `1 0.00` |
| Identificador `999999999999` e valor 1234.56 | `999999999999 1234.56` |

Os valores saíram com duas casas e com ponto, a partir de `BigDecimal`.

## O que estes testes não cobrem

Não foi executado um caso com `N = 200000` palavras, nem com `Q = 200000` compras. Os programas usam `BufferedReader` e fazem uma operação de mapa por elemento, e o caso de 200.000 somas de prefixo acima exercita esse volume em um dos `Main`. Não houve teste de concorrência: nenhum exemplo sincroniza acesso ao mapa, fora o fato de `Hashtable` ser sincronizado por implementação.
