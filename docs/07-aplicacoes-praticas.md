# 7. Aplicações práticas

[Anterior: Tabelas hash em Java](06-tabelas-hash-java.md) · [Guia](guia-de-estudos.md) · [Referências](referencias.md)

Tabela hash entra bem quando a operação dominante é: **dada esta chave, encontre o registro, diga se ele existe, ou atualize o valor**. A chave precisa identificar o que se busca. Se a pergunta pede intervalo, ordenação ou "os k menores", outra estrutura combina melhor. Essa fronteira está em [Complexidade](05-complexidade.md).

## Cadastro de usuários

A chave é um identificador estável: CPF, matrícula, e-mail ou id numérico. O valor é o objeto com nome, telefone e demais campos.

Buscar o CPF em uma lista percorre cadastros até acertar. No mapa, a busca recalcula o balde daquela chave. Cadastrar de novo o mesmo CPF vira atualização, ou é recusado depois de um `containsKey`. O exemplo [`CadastroProdutos.java`](../exemplos/hashmap/CadastroProdutos.java) é o mesmo desenho, com código de produto no lugar do CPF.

Use hashing aqui quando o acesso é pontual. Para emitir a lista telefônica em ordem alfabética, ordene as chaves na hora de imprimir ou use uma estrutura ordenada.

## Cache

Um cache guarda o resultado de uma operação cara para a próxima vez. A chave descreve o pedido ("cotação de USD-BRL", "página 42 do relatório") e o valor é a resposta já calculada.

`containsKey` decide se dá para reaproveitar. `put` grava o resultado novo. Quando o cache tem tamanho máximo, um `LinkedHashMap` em ordem de acesso permite remover a entrada menos recentemente usada. O ganho existe quando a mesma chave se repete. Se cada chave aparece uma vez só, o cache só ocupa memória.

## Contagem de frequência

A chave é o item contado (palavra, produto, status) e o valor é um inteiro. Cada ocorrência faz `getOrDefault(chave, 0) + 1`.

É o padrão de [`FrequenciaPalavras.java`](../exemplos/hashmap/FrequenciaPalavras.java) e do [exercício 1](../problemas/01-frequencia-palavras/enunciado.md). Com `n` palavras, o mapa faz `n` atualizações em tempo médio constante cada, e a ordenação alfabética da saída custa `O(u log u)`, onde `u` é a quantidade de palavras distintas. Contar com uma lista, procurando a palavra a cada ocorrência, seria proporcional a `n · u`.

## Verificação de duplicidade

"Este e-mail já foi usado?" e "este número já apareceu no arquivo?" são buscas de pertinência. `HashSet` guarda o que já foi visto. `add` devolve `false` quando o elemento é repetido.

[`ElementosUnicos.java`](../exemplos/hashset/ElementosUnicos.java) usa isso para filtrar uma sequência. O [exercício 2](../problemas/02-soma-de-pares/enunciado.md) guarda valores já percorridos para achar, em tempo médio linear, um complemento que feche a soma.

## Agrupamento

Às vezes a chave não é o dado original: é uma forma normalizada. Dois anagramas, como "roma" e "amor", produzem a mesma chave "amor" quando as letras são ordenadas. O valor do mapa é a lista de palavras daquele grupo.

Esse é o [exercício 4](../problemas/04-agrupamento-anagramas/enunciado.md). A mesma ideia agrupa clientes por cidade, logs por código de erro ou arquivos por hash de conteúdo. A qualidade do agrupamento depende da função que gera a chave, não de o `HashMap` "entender" anagramas.

## Indexação

Índice é uma tabela à parte que aponta para o registro completo. O banco pode guardar os pedidos em uma lista ou em disco e manter `id → posição` em um mapa. A consulta pelo id não varre os pedidos.

O [exercício 5](../problemas/05-historico-compras/enunciado.md) é um índice em memória: o identificador da compra leva ao valor total em tempo médio constante. Com até 200.000 operações, esse custo médio importa. Uma lista obrigaria cada consulta a percorrer o histórico.

## Autenticação e sessão

Depois do login, o servidor cria um identificador de sessão opaco e guarda `token → usuário`. Cada requisição seguinte apresenta o token. O mapa devolve o usuário sem vasculhar todas as sessões.

A chave precisa ser difícil de adivinhar, e isso é assunto de segurança, não da tabela. A tabela só resolve a busca. Também é a tabela que torna barato invalidar uma sessão: `remove(token)`.

## Histórico de operações

Um histórico indexado por id de operação permite "mostre a compra 1001" sem ler o dia inteiro. Se a pergunta mudar para "mostre as compras das 14h às 15h", o mapa por id não ajuda: falta ordem de tempo. Aí um registro ordenado por instante, ou uma lista cronológica, responde ao intervalo. Os dois podem coexistir: a lista preserva a história, o mapa acha o evento pelo identificador.

## Quando hashing é a escolha certa

Use tabela hash quando as quatro frases abaixo forem verdadeiras ao mesmo tempo.

1. Existe uma chave clara para cada registro.
2. As operações principais são inserir, buscar, atualizar, remover ou testar existência por essa chave.
3. O volume é grande o bastante para uma busca linear aparecer no tempo de resposta, ou o enunciado já exige solução linear em `n` até 200.000.
4. A aplicação não depende de ordem, de mínimo ou de intervalo sobre as chaves. Se depender, ordene só a saída, ou escolha uma árvore.

Os exercícios do repositório cobrem contagem, complemento de uma soma, soma de prefixos, agrupamento por chave derivada e consulta de cadastro. Nenhum deles se resolve "só com um `put` e um `get`" sem uma modelagem da chave. O enunciado de cada um está em [`problemas/`](../problemas).
