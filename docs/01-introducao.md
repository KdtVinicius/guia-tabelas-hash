# 1. Introdução às estruturas de dados

[Guia de estudos](guia-de-estudos.md) · Próximo: [Funcionamento](02-funcionamento.md)

## O que é uma estrutura de dados

Uma estrutura de dados é uma forma de organizar informações para que o programa consiga guardar, encontrar, alterar e remover esses dados. O mesmo conjunto de informações pode ser organizado de jeitos diferentes, e o jeito escolhido muda o trabalho necessário para cada operação.

Pense em 8 mil fichas de alunos. Dá para empilhá-las na ordem em que chegaram, guardá-las em ordem alfabética ou separá-las em pastas pelo número de matrícula. A pilha é simples de montar, mas achar uma matrícula específica exige folhear as fichas. A pasta certa, quando existe uma regra para escolhê-la, encurta essa procura.

Em programa, a "ficha" é um objeto ou um registro, e a "gaveta" é uma posição de memória organizada pela estrutura.

## Para que servem

Estruturas de dados existem para equilibrar três coisas:

- **rapidez** das operações que o sistema faz o tempo todo;
- **memória** usada para manter a organização;
- **facilidade** de implementar e de entender o código.

Não existe uma estrutura campeã em tudo. Uma lista é ótima para percorrer todo mundo em sequência. Uma tabela hash é ótima para responder "qual é o registro desta chave?". Uma árvore de busca é ótima quando também precisamos dos dados em ordem.

## Exemplos de estruturas conhecidas

| Estrutura | Ideia | Pergunta que ela responde bem |
|---|---|---|
| Vetor (array) | Itens lado a lado, acessados pela posição | Qual é o elemento da posição `i`? |
| Lista encadeada | Cada item aponta para o próximo | Inserir e remover no meio sem deslocar o restante |
| Pilha | Último a entrar é o primeiro a sair | Desfazer a última ação |
| Fila | Primeiro a entrar é o primeiro a sair | Atender na ordem de chegada |
| Árvore de busca | Cada nó separa chaves menores e maiores | Encontrar uma chave e percorrer em ordem |
| Tabela hash | Uma função transforma a chave em uma posição | Encontrar o registro desta chave |

O vetor responde depressa quando você já sabe a posição. Na prática, o usuário quase nunca pede "o cadastro da posição 4.382". Ele pede "o cadastro do CPF 123.456.789-09" ou "o produto de código 307".

## O que diferencia uma tabela hash

Nas outras estruturas, achar um dado por um identificador costuma depender de percorrer elementos ou de seguir uma ordem. Na tabela hash, o programa **calcula** a posição a partir da própria chave.

A conta é feita por uma função hash. Se a função espalha bem as chaves, a inserção, a busca, a atualização e a remoção acontecem em tempo médio constante: o trabalho não cresce quando a tabela passa de mil para cem mil registros, desde que ela seja redimensionada para não ficar saturada. Esse comportamento está detalhado em [Complexidade](05-complexidade.md) e em [Fator de carga](04-fator-de-carga.md).

O preço dessa velocidade é a perda de ordem. Chaves próximas, como 101 e 102, podem cair em posições distantes. Por isso a tabela hash não serve, sozinha, para listar "todos os nomes de A até D" ou "todas as compras entre R$ 50 e R$ 80".

## Por que tabelas hash são importantes

Grande parte dos sistemas faz a mesma pergunta milhões de vezes: dado um identificador, devolva o registro. Alguns exemplos:

- localizar um usuário pelo CPF em um cadastro com milhares de pessoas;
- verificar se um e-mail já está cadastrado antes de criar outra conta;
- contar quantas vezes cada palavra aparece em um texto;
- guardar o resultado recente de uma consulta para não recalculá-lo (cache);
- associar o token de uma sessão ao usuário logado;
- agrupar palavras que são anagramas.

Em Java, esse recurso está pronto em `HashMap` e `HashSet`, estudados em [Tabelas hash em Java](06-tabelas-hash-java.md). Por baixo, as duas classes usam a mesma ideia desta seção: transformar a chave em um índice de um vetor de baldes.

## Uma situação para comparar

Um sistema escolar tem 10.000 alunos e precisa abrir a ficha a partir da matrícula.

**Lista ou vetor sem ordem.** O programa olha o primeiro aluno, o segundo, o terceiro, até encontrar a matrícula. No pior caso olha os 10.000. Se a matrícula não existir, olha os 10.000 também.

**Tabela hash.** O programa aplica a função hash à matrícula, cai em uma gaveta e olha só os poucos registros daquela gaveta. Com uma função razoável e fator de carga controlado, essa gaveta tem um punhado de fichas, não as 10.000.

A diferença aparece para o usuário como tempo de resposta. Aparece para o programador como a escolha da estrutura certa para a pergunta certa.

O próximo capítulo mostra a conta que escolhe a gaveta: [Funcionamento da tabela hash](02-funcionamento.md).
