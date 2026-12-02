# Histórico de compras

[Guia de estudos](../../docs/guia-de-estudos.md) · [Aplicações](../../docs/07-aplicacoes-praticas.md) · Solução: [Main.java](Main.java)

## Título

Consultas sobre um histórico de compras.

## Dificuldade

Intermediário/avançado, pelo volume de operações e pelo cuidado com o valor monetário. A ideia de estrutura é a busca por identificador.

## Enunciado

Uma plataforma de comércio quer consultar compras pelo identificador, no meio de uma sequência de registros novos.

Cada compra tem:

- um identificador único;
- um valor total.

O sistema processa `Q` operações de dois tipos.

**Operação 1.** `1 identificador valor`. Registra a compra. O identificador ainda não existe.

**Operação 2.** `2 identificador`. Imprime os dados da compra. Se o identificador não foi registrado, imprime `NAO ENCONTRADO`.

O formato acima é o contrato de entrada e saída. O registro guardado no mapa contém o identificador e o valor total.

## Contextualização

Cada consulta pergunta por um identificador. Uma lista de compras obrigaria a operação 2 a percorrer o histórico. Com 200.000 operações, uma busca linear por consulta não se sustenta. `HashMap<Long, Compra>` leva o identificador ao objeto em tempo médio constante.

O valor é dinheiro com duas casas decimais. `double` representa frações binárias e pode transformar `0.10` em um valor que não imprime `0.10`. `BigDecimal`, construído a partir da string da entrada, guarda o decimal exato.

## Entrada

A primeira linha contém `Q`. Cada uma das `Q` linhas seguintes é uma operação.

```text
8
1 1001 50.00
1 1002 120.50
1 1003 89.90
2 1001
2 1005
1 1005 200.00
2 1005
2 1002
```

## Saída

Uma linha para cada operação 2, na ordem em que as consultas aparecem. Compra encontrada: identificador, um espaço e o valor com duas casas decimais, usando ponto. Compra ausente: `NAO ENCONTRADO`. Não imprima mensagens de cadastro nem linhas extras.

```text
1001 50.00
NAO ENCONTRADO
1005 200.00
1002 120.50
```

## Restrições

- `1 <= Q <= 200000`
- Identificadores são inteiros positivos e cabem em `long`.
- Identificadores de compra não se repetem na operação 1.
- Valores têm duas casas decimais e usam ponto como separador.

## Explicação do exemplo

| Operação | Efeito na saída |
|---|---|
| registra 1001 com 50.00 | nada |
| registra 1002 com 120.50 | nada |
| registra 1003 com 89.90 | nada |
| consulta 1001 | `1001 50.00` |
| consulta 1005 | `NAO ENCONTRADO` |
| registra 1005 com 200.00 | nada |
| consulta 1005 | `1005 200.00` |
| consulta 1002 | `1002 120.50` |

A compra 1003 fica armazenada e nenhuma consulta a pede. Consultar 1005 antes do registro falha; consultar depois encontra o valor.

## Estratégia

Crie uma classe `Compra` com o identificador e um `BigDecimal`. Leia o valor com `new BigDecimal(texto)`, nunca com `Double.parseDouble`. Ajuste a escala para 2 com `setScale(2, RoundingMode.HALF_UP)` e imprima com `toPlainString()`, que usa ponto e não depende do idioma do sistema.

A operação 1 faz `put`. A operação 2 faz `get`. Referência `null` significa identificador ausente.

Leia com `BufferedReader` e `StringTokenizer`. Monte a saída em um `StringBuilder` se quiser gravar tudo de uma vez; o que importa é não misturar texto de depuração com o formato pedido.

## Complexidade

- Tempo esperado: `O(1)` por operação, portanto `O(q)` no total.
- Espaço: `O(q)` no pior caso, em que toda operação é um registro.

## Como executar

```bash
javac -encoding UTF-8 Main.java
java Main
```

## Casos de teste adicionais

**Caso 1. Consulta com o histórico vazio**

```text
2
2 1
2 1
```

```text
NAO ENCONTRADO
NAO ENCONTRADO
```

**Caso 2. A mesma compra consultada duas vezes**

```text
3
1 7 1.25
2 7
2 7
```

```text
7 1.25
7 1.25
```

**Caso 3. Ausências seguidas de um registro**

```text
4
2 3
2 4
1 4 10.00
2 4
```

```text
NAO ENCONTRADO
NAO ENCONTRADO
4 10.00
```

**Caso 4. Centavos e valor zero**

```text
2
1 9 0.10
2 9
```

```text
9 0.10
```

```text
2
1 1 0.00
2 1
```

```text
1 0.00
```

**Caso 5. Identificador que não cabe em `int` de 32 bits**

`999999999999` é maior que `2^31 - 1`. A chave do mapa é `Long`.

```text
2
1 999999999999 1234.56
2 999999999999
```

```text
999999999999 1234.56
```
