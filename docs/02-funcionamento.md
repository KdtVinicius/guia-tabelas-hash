# 2. Funcionamento de uma tabela hash

[Anterior: Introdução](01-introducao.md) · [Guia](guia-de-estudos.md) · Próximo: [Colisões](03-colisoes.md)

## A ideia em uma frase

Uma tabela hash guarda pares **chave → valor** em um vetor. A posição do vetor não é escolhida na mão: uma **função hash** calcula essa posição a partir da chave.

Imagine um mural de recados com 10 ganchos, numerados de 0 a 9. Cada recado tem um número de protocolo. Em vez de pendurar os recados em ordem de chegada, usamos o último dígito do protocolo para escolher o gancho. O protocolo 307 termina em 7, então vai para o gancho 7. Quando alguém pedir o protocolo 307, olhamos direto o gancho 7.

## Quatro palavras que se repetem o tempo todo

| Termo | Significado | No mural |
|---|---|---|
| Chave (key) | O identificador usado para buscar | Número do protocolo |
| Valor (value) | A informação associada à chave | O texto do recado |
| Índice (index) | A posição do vetor onde o par fica | O número do gancho |
| Função hash | A regra que transforma chave em índice | "usar o último dígito" |

A chave identifica o registro. O valor é o que queremos recuperar. Duas chaves diferentes podem, por um tempo, apontar para o mesmo índice; isso é uma [colisão](03-colisoes.md). O valor, sozinho, não escolhe a posição.

## A função hash deste material

Nos exemplos numéricos usamos uma tabela de **10 posições** e a função

```text
h(k) = k % 10
```

`%` é o resto da divisão inteira. O resto da divisão por 10 é exatamente o último dígito de um inteiro não negativo. Os índices possíveis são 0, 1, 2, 3, 4, 5, 6, 7, 8 e 9.

Esta função é boa para aprender e fraca para um sistema real: toda chave terminada em 7 disputa o mesmo gancho. Ela aparece aqui porque a conta cabe no papel. A implementação didática do repositório usa `Math.floorMod`, que tem o mesmo resultado para chaves positivas e continua válido para chaves negativas. O operador `%` do Java, com chave negativa, pode produzir resto negativo, e resto negativo não é um índice de vetor.

## Exemplo completo: as chaves 101, 205, 307 e 412

Cada chave guarda o nome de uma pessoa.

| Chave | Conta | Índice | Valor |
|---|---|---|---|
| 101 | 101 = 10 × 10 + 1 | 1 | Ana |
| 205 | 205 = 20 × 10 + 5 | 5 | Bruno |
| 307 | 307 = 30 × 10 + 7 | 7 | Carla |
| 412 | 412 = 41 × 10 + 2 | 2 | Diego |

Organização final da tabela:

```text
índice | par chave → valor
-------+-------------------
  0    | (vazio)
  1    | 101 → Ana
  2    | 412 → Diego
  3    | (vazio)
  4    | (vazio)
  5    | 205 → Bruno
  6    | (vazio)
  7    | 307 → Carla
  8    | (vazio)
  9    | (vazio)
```

Para buscar Carla, não olhamos os dez ganchos. Calculamos `h(307) = 7` e lemos a posição 7.

O desenho em código, ainda sem tratar colisão, é só a relação entre os três conceitos:

```java
int indice = Math.floorMod(chave, 10);
```

Para estas quatro chaves os índices são distintos. O capítulo seguinte mostra o que fazer quando não são.

## Operações fundamentais

As quatro operações usam a mesma porta de entrada: calcular o índice. O que muda é o que fazemos ao chegar lá. Os trechos abaixo usam `HashMap` para mostrar a operação em Java. A versão em que o índice aparece explicitamente está em [`TabelaHash.java`](../exemplos/implementacao-propria/TabelaHash.java).

### Inserção

Inserir é colocar um par novo na posição calculada. Se a chave já existe, uma tabela usada como dicionário **atualiza** o valor em vez de guardar a chave duas vezes. Chave duplicada faria a busca ficar ambígua.

Exemplo: inserir `101 → Ana`.

1. Calcular `h(101) = 1`.
2. A posição 1 está livre.
3. Guardar o par nessa posição.

```java
Map<Integer, String> tabela = new HashMap<>();
tabela.put(101, "Ana");
```

`put` é o nome usado pelo Java para essa inserção.

### Busca

Buscar é recalcular o índice e ler o valor da chave pedida.

Exemplo: buscar a chave 205.

1. Calcular `h(205) = 5`.
2. Olhar a posição 5.
3. Encontrar `205 → Bruno` e devolver `"Bruno"`.

Se a posição estiver vazia, ou se a chave não estiver entre os pares daquela posição, a busca informa que a chave não existe.

```java
String nome = tabela.get(205);
```

### Remoção

Remover é localizar a chave pelo índice e apagar aquele par. As outras posições permanecem como estão.

Exemplo: remover 412.

1. Calcular `h(412) = 2`.
2. Confirmar que a posição 2 guarda a chave 412.
3. Apagar o par. A posição 2 volta a ficar vazia.

```java
tabela.remove(412);
```

Uma busca seguinte por 412 precisa responder "não encontrado". Apagar só o valor e deixar a chave continuaria dizendo que Diego existe.

### Atualização

Atualizar é localizar a chave e trocar o valor, mantendo a chave e, em geral, o índice. Como o índice depende da chave, mudar o nome de Diego não move o par de lugar.

Exemplo: o protocolo 307 passa a apontar para "Carla Souza".

1. Calcular `h(307) = 7`.
2. Encontrar a chave 307.
3. Substituir `"Carla"` por `"Carla Souza"`.

```java
tabela.put(307, "Carla Souza");
```

No `HashMap`, inserir e atualizar usam o mesmo método: `put`. Se a chave é nova, o par entra. Se a chave já está lá, o valor é substituído. Na implementação própria deste repositório a separação fica visível: `inserir` percorre a lista da posição e, ao achar a mesma chave, troca o valor sem aumentar a quantidade de elementos.

## O caminho inteiro, em ordem

```text
chave 307
   |
   |  h(307) = 307 % 10
   v
índice 7
   |
   v
posição 7 do vetor  --->  307 → Carla
```

Busca, remoção e atualização repetem esse caminho. Nenhuma delas percorre a tabela do índice 0 até o 9 quando a função consegue apontar a gaveta certa.

Quando duas chaves calculam o mesmo índice, uma posição precisa guardar mais de um par. Esse é o assunto de [Colisões](03-colisoes.md).
