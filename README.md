# Tabelas Hash

Material de estudo e de prática sobre tabelas hash, para a disciplina de Estrutura de Dados.

## Identificação

| Campo | Valor |
|---|---|
| Nome do grupo | [A definir] |
| Tema | Tabelas Hash |
| Disciplina | Estrutura de Dados |
| Instituição | [A definir] |
| Professor | [A definir] |

Os campos com `[A definir]` ficam assim até o grupo informar os nomes.

## Apresentação

O repositório explica a estrutura para quem ainda não estudou tabelas hash e acompanha a explicação com código Java executável. A parte teórica cobre função hash, colisões, fator de carga e complexidade. A parte prática usa `HashMap` e `HashSet`, implementa uma tabela com encadeamento separado e resolve cinco problemas no estilo de maratona de programação. Cada problema usa a tabela de um jeito diferente: contagem, complemento de uma soma, soma de prefixos, agrupamento e consulta por identificador.

A apresentação em slides não faz parte desta etapa.

## Conteúdo

- [Guia de estudos](docs/guia-de-estudos.md)
- [01. Introdução](docs/01-introducao.md)
- [02. Funcionamento](docs/02-funcionamento.md)
- [03. Colisões](docs/03-colisoes.md)
- [04. Fator de carga](docs/04-fator-de-carga.md)
- [05. Complexidade](docs/05-complexidade.md)
- [06. Tabelas hash em Java](docs/06-tabelas-hash-java.md)
- [07. Aplicações práticas](docs/07-aplicacoes-praticas.md)
- [Referências](docs/referencias.md)
- [Casos de teste](testes/casos-de-teste.md)

Exemplos:

- [Cadastro de produtos](exemplos/hashmap/CadastroProdutos.java)
- [Frequência de palavras](exemplos/hashmap/FrequenciaPalavras.java)
- [Comparação entre mapas](exemplos/hashmap/ComparacaoMapas.java)
- [Contrato de hashCode e equals](exemplos/hashmap/ContratoHashCodeEquals.java)
- [Elementos únicos](exemplos/hashset/ElementosUnicos.java)
- [Tabela hash com encadeamento](exemplos/implementacao-propria/TabelaHash.java)

Exercícios:

- [01. Frequência de palavras](problemas/01-frequencia-palavras/enunciado.md)
- [02. Soma de pares](problemas/02-soma-de-pares/enunciado.md)
- [03. Subarrays com soma K](problemas/03-subarrays-soma-k/enunciado.md)
- [04. Agrupamento de anagramas](problemas/04-agrupamento-anagramas/enunciado.md)
- [05. Histórico de compras](problemas/05-historico-compras/enunciado.md)

## Tecnologias

Os programas usam somente a biblioteca padrão do Java. Não há Maven, Gradle nem dependência externa.

A validação deste repositório foi feita com **OpenJDK 21.0.8** (javac 21.0.8). No ambiente de validação o `java` do IntelliJ não estava no `PATH`; os comandos abaixo pressupõem um JDK 21 instalado e disponível no terminal.

## Como executar

Os arquivos estão no pacote padrão. Compile com `-encoding UTF-8` para os acentos dos comentários e das mensagens. Rode os comandos na raiz do repositório.

```bash
javac -encoding UTF-8 exemplos/hashmap/CadastroProdutos.java
java -cp exemplos/hashmap CadastroProdutos
```

O mesmo padrão vale para os outros exemplos: o diretório do arquivo é o classpath, e o nome da classe é o nome do arquivo.

```bash
javac -encoding UTF-8 exemplos/hashmap/FrequenciaPalavras.java
java -cp exemplos/hashmap FrequenciaPalavras

javac -encoding UTF-8 exemplos/hashmap/ComparacaoMapas.java
java -cp exemplos/hashmap ComparacaoMapas

javac -encoding UTF-8 exemplos/hashmap/ContratoHashCodeEquals.java
java -cp exemplos/hashmap ContratoHashCodeEquals

javac -encoding UTF-8 exemplos/hashset/ElementosUnicos.java
java -cp exemplos/hashset ElementosUnicos

javac -encoding UTF-8 exemplos/implementacao-propria/TabelaHash.java
java -cp exemplos/implementacao-propria TabelaHash
```

Cada exercício tem a própria classe `Main` e lê a entrada padrão. Entre na pasta do problema para os dois arquivos não se misturarem:

```bash
cd problemas/01-frequencia-palavras
javac -encoding UTF-8 Main.java
java Main
```

No Windows, o caminho usa barra invertida (`problemas\01-frequencia-palavras`). A entrada de exemplo pode ser digitada no terminal ou redirecionada de um arquivo. Encerre a entrada interativa com Ctrl+Z e Enter no Windows, ou Ctrl+D no Linux e no macOS.

## Organização

```text
.
├── README.md
├── docs/
│   ├── guia-de-estudos.md
│   ├── 01-introducao.md
│   ├── 02-funcionamento.md
│   ├── 03-colisoes.md
│   ├── 04-fator-de-carga.md
│   ├── 05-complexidade.md
│   ├── 06-tabelas-hash-java.md
│   ├── 07-aplicacoes-praticas.md
│   └── referencias.md
├── exemplos/
│   ├── hashmap/
│   ├── hashset/
│   └── implementacao-propria/
├── problemas/
│   ├── 01-frequencia-palavras/
│   ├── 02-soma-de-pares/
│   ├── 03-subarrays-soma-k/
│   ├── 04-agrupamento-anagramas/
│   └── 05-historico-compras/
└── testes/
    └── casos-de-teste.md
```

Cada pasta de problema contém `enunciado.md` e `Main.java`. Os arquivos `.class` gerados pelo compilador estão no `.gitignore` e não fazem parte do material.
