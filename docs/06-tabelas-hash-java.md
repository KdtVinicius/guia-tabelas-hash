# 6. Tabelas hash em Java

[Anterior: Complexidade](05-complexidade.md) · [Guia](guia-de-estudos.md) · Próximo: [Aplicações](07-aplicacoes-praticas.md)

Java já traz tabelas hash na biblioteca padrão, no pacote `java.util`. Os programas deste capítulo estão em [`exemplos/`](../exemplos) e usam só essa biblioteca, sem dependência externa.

## Quatro classes

| Classe | O que guarda | Ordem de iteração | `null` | Sincronizada |
|---|---|---|---|---|
| `HashMap` | Pares chave → valor | Indefinida. A documentação diz que a classe não garante a ordem, nem que a ordem permaneça a mesma ao longo do tempo | Uma chave `null` e valores `null` | Não |
| `LinkedHashMap` | Pares chave → valor, mais uma lista duplamente encadeada entre as entradas | Definida. No construtor usual, é a ordem de inserção. Um construtor específico usa a ordem de acesso, da entrada menos recente para a mais recente | Permite `null`, como o `HashMap` | Não |
| `Hashtable` | Pares chave → valor | A documentação não oferece a ordem de inserção como contrato | Chave e valor precisam ser não `null`. A documentação diz que qualquer objeto não `null` pode ser chave ou valor | Sim |
| `HashSet` | Elementos únicos, sem valor associado | Indefinida, como o `HashMap` | Permite um elemento `null` | Não |

A documentação de `HashMap` descreve a classe como aproximadamente equivalente a `Hashtable`, com duas diferenças centrais: `HashMap` não é sincronizado e aceita `null`. A documentação de `Hashtable` recomenda `HashMap` quando a sincronização não é necessária, e `ConcurrentHashMap` quando se quer uma implementação concorrente de alto desempenho. Para código novo de um único fluxo, `HashMap` é a classe deste material.

`HashSet` é um conjunto apoiado em uma instância de `HashMap`. Guardar o elemento `x` equivale a usá-lo como chave. Por isso `add` não duplica elemento, e a ordem de iteração também não faz parte do contrato. A documentação informa tempo constante esperado para `add`, `remove`, `contains` e `size`, desde que a função hash espalhe os elementos entre os baldes. A capacidade inicial padrão do mapa interno é 16 e o fator de carga padrão é 0,75.

`LinkedHashMap` mantém, além dos baldes, uma lista duplamente encadeada que atravessa todas as entradas. Essa lista define a ordem do percurso. Chamar `put` de novo para uma chave que já existe troca o valor e **não** muda o lugar da chave na ordem de inserção. O modo de ordem de acesso serve para cache LRU: ler ou atualizar uma entrada move essa entrada. A iteração custa tempo proporcional ao número de entradas, e não à capacidade do vetor de baldes.

Nenhuma dessas classes substitui uma árvore quando o programa precisa de intervalo ou de chave mínima. Para isso existe `TreeMap`, que fica fora do escopo deste capítulo.

## HashMap: métodos usados o tempo todo

```java
Map<Integer, String> alunos = new HashMap<>();

alunos.put(101, "Ana");                 // insere ou atualiza
String nome = alunos.get(101);         // "Ana", ou null se a chave não existe
alunos.remove(101);                     // remove o par

boolean temChave = alunos.containsKey(101);
boolean temValor = alunos.containsValue("Ana"); // percorre valores

String seguro = alunos.getOrDefault(999, "desconhecido");

int quantidade = alunos.size();
boolean vazia = alunos.isEmpty();
alunos.clear();
```

| Método | Efeito |
|---|---|
| `put(chave, valor)` | Associa o valor à chave. Se a chave já existia, devolve o valor anterior e fica com o novo |
| `get(chave)` | Devolve o valor da chave, ou `null` se a chave não está no mapa. `null` também é um valor permitido, então `containsKey` distingue "chave ausente" de "chave mapeada para null" |
| `remove(chave)` | Remove o par e devolve o valor que estava associado, ou `null` |
| `containsKey(chave)` | Informa se a chave está no mapa. É a busca por chave, caso médio `O(1)` |
| `containsValue(valor)` | Informa se algum valor igual àquele existe. Percorre os valores: é `O(n)`, não uma busca hash |
| `getOrDefault(chave, padrao)` | Devolve o valor da chave, ou `padrao` se a chave não está associada. Evita testar `null` na mão |
| `size()` | Quantidade de pares |
| `isEmpty()` | Verdadeiro quando `size()` é 0 |
| `clear()` | Remove todos os pares |

O cadastro de produtos em [`CadastroProdutos.java`](../exemplos/hashmap/CadastroProdutos.java) exercita essa lista: cadastra, consulta, atualiza, remove, testa existência, percorre e limpa. A contagem de palavras em [`FrequenciaPalavras.java`](../exemplos/hashmap/FrequenciaPalavras.java) usa `getOrDefault` de propósito.

`getOrDefault` cabe bem em contagem:

```java
int vezes = frequencia.getOrDefault(palavra, 0);
frequencia.put(palavra, vezes + 1);
```

Se a palavra nunca apareceu, o mapa não tem a chave e `get` devolveria `null`. Somar 1 a `null` quebraria o programa. `getOrDefault` devolve 0 nesse caso, e a primeira ocorrência fica registrada como 1. `merge` faz a mesma contagem em uma chamada; o exemplo mostra `getOrDefault` porque o passo fica visível.

## HashSet: métodos usados o tempo todo

```java
Set<Integer> unicos = new HashSet<>();

boolean entrou = unicos.add(4);       // true na primeira vez
boolean deNovo = unicos.add(4);       // false: 4 já está no conjunto
boolean existe = unicos.contains(4);
boolean saiu = unicos.remove(4);

int quantidade = unicos.size();
boolean vazio = unicos.isEmpty();
unicos.clear();
```

| Método | Efeito |
|---|---|
| `add(elemento)` | Insere se ainda não existe. Devolve `true` quando o conjunto mudou |
| `contains(elemento)` | Informa se o elemento está no conjunto |
| `remove(elemento)` | Remove se existir. Devolve `true` quando removeu |
| `size()` | Quantidade de elementos |
| `isEmpty()` | Verdadeiro quando não há elementos |
| `clear()` | Esvazia o conjunto |

[`ElementosUnicos.java`](../exemplos/hashset/ElementosUnicos.java) recebe uma sequência com repetições e usa `HashSet` para ficar só com uma cópia de cada valor. Como a ordem do conjunto é indefinida, o programa ordena uma lista à parte na hora de imprimir. A ordenação é da exibição, não uma propriedade do `HashSet`.

## Por que a ordem do HashMap não é a ordem de inserção

`HashMap` guarda cada par no balde calculado a partir do hash. Inserir "Ana" e depois "Bruno" não cria uma fila. O percurso `for (chave : mapa.keySet())` visita os baldes segundo a organização interna da tabela.

A documentação é explícita: a classe não garante ordem. Dois JDKs, ou a mesma tabela antes e depois de um rehashing, podem percorrer as chaves em sequências diferentes. Código que precisa imprimir em ordem alfabética deve ordenar as chaves, como faz o exercício de frequência de palavras. Código que precisa lembrar a ordem de chegada deve usar `LinkedHashMap`.

[`ComparacaoMapas.java`](../exemplos/hashmap/ComparacaoMapas.java) insere as mesmas chaves em um `HashMap`, em um `LinkedHashMap` e em um `Hashtable`, e imprime o percurso de cada um. A ordem estável que o teste verifica é a do `LinkedHashMap`.

## hashCode e equals

Toda classe herda de `Object` dois métodos que o `HashMap` usa em conjunto.

`hashCode` devolve um `int` calculado a partir do estado do objeto. O mapa usa esse número para escolher o balde.

`equals` responde se dois objetos representam a mesma chave. O mapa usa esse método para procurar, dentro do balde, a chave certa.

O contrato que a documentação de `Object` exige, e que as coleções hash pressupõem:

1. Se `a.equals(b)` é verdadeiro, então `a.hashCode()` e `b.hashCode()` são iguais.
2. Enquanto o objeto não muda de estado, `hashCode` devolve o mesmo valor.
3. O contrário não é obrigatório: hash igual não significa objetos iguais. Hashes iguais com objetos diferentes são uma colisão, e são permitidos.

O caminho de `map.get(chave)` é:

```text
código = chave.hashCode()
balde  = espalhar(código) entre as posições da tabela
dentro do balde, devolver o valor cuja chave.equals(chave buscada)
```

No OpenJDK, o espalhamento mistura o `hashCode` com um deslocamento, `h ^ (h >>> 16)`, para que os bits altos também influenciem o índice quando a tabela ainda é pequena. Isso é detalhe da implementação, não do contrato de `Map`. Outro detalhe do OpenJDK, a partir do Java 8: uma lista de balde que fica longa pode ser convertida em árvore, o que encurta o pior caso daquela posição. O contrato público continua descrevendo tempo constante quando o hash espalha bem os elementos.

### Por que colisões existem dentro do HashMap

O vetor interno tem um número finito de baldes. O `hashCode` é um `int`, e vários objetos podem devolver o mesmo `int`. Mesmo códigos diferentes podem cair no mesmo balde depois do módulo, ou da máscara, da capacidade. A colisão não impede a busca correta: dentro do balde, `equals` separa as chaves. Impede apenas a promessa de que cada busca olha um único objeto.

Uma chave cujo `hashCode` é constante coloca todo mundo no mesmo balde. A busca continua correta por causa de `equals`, e deixa de ser rápida.

### O bug de implementar só um dos dois

Se `equals` compara a matrícula, mas `hashCode` usa outro dado (o caso comum é deixar o `hashCode` de `Object`, baseado na identidade do objeto), dois alunos com a mesma matrícula são iguais e mesmo assim podem cair em baldes diferentes. `put` guarda o aluno em um balde e `get` com outra instância igual procura em outro. O mapa responde que a chave não existe. O exemplo executável força os códigos 1 e 2, que caem em baldes distintos de um `HashMap` recém-criado, para o resultado não depender do acaso.

Se `hashCode` usa a matrícula e `equals` não é sobrescrito, dois alunos de mesma matrícula têm o mesmo hash e `equals` ainda responde falso, porque `Object.equals` testa se é o mesmo objeto. O mapa pode guardar os dois.

A regra prática: sobrescreva os dois, usando os mesmos campos nos dois. [`ContratoHashCodeEquals.java`](../exemplos/hashmap/ContratoHashCodeEquals.java) mostra um par consistente, um par em que `equals` e `hashCode` usam dados diferentes, e um hash constante que força colisão sem perder a busca.

Campos usados em `hashCode` ou `equals` não devem mudar enquanto o objeto for chave de um `HashMap`. Mudar a matrícula muda o balde em que a busca procura, e a entrada fica perdida no balde antigo.

## O que executar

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

Os comandos assumem a raiz do repositório e um JDK 21 no `PATH`. A validação deste projeto usou o OpenJDK 21.0.8.
