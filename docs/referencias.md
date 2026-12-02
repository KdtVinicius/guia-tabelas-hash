# Referências

[Guia de estudos](guia-de-estudos.md)

As obras abaixo são a base conceitual do material. Este repositório não fixa edição nem número de página: os capítulos de tabelas hash dessas obras tratam de encadeamento, endereçamento aberto, fator de carga e hash codes, que são os temas de [`docs/`](../docs).

## Referências bibliográficas

- Cormen, T. H.; Leiserson, C. E.; Rivest, R. L.; Stein, C. *Introduction to Algorithms*. MIT Press. O livro tem mais de uma edição; o texto deste repositório não amarra a leitura a uma edição específica.
- Morin, P. *Open Data Structures*. Edição com os exemplos em Java, capítulo 5, *Hash Tables*: <https://opendatastructures.org/ods-java/5_Hash_Tables.html>. A página do projeto é <https://opendatastructures.org/>.

A análise de caso médio do endereçamento aberto citada em [Complexidade](05-complexidade.md) (limite de `1/(1-α)` para busca sem sucesso e de `(1/α)·ln(1/(1-α))` para busca com sucesso, sob hashing uniforme) é a análise clássica apresentada em *Introduction to Algorithms*.

## Documentação oficial consultada

Estes links foram usados para descrever o comportamento de biblioteca, não como bibliografia do algoritmo.

- Oracle. *Map (Java SE 21)*. <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Map.html>
- Oracle. *HashMap (Java SE 21)*. <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashMap.html>
- Oracle. *HashSet (Java SE 21)*. <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html>
- Oracle. *LinkedHashMap (Java SE 21)*. <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedHashMap.html>
- Oracle. *Hashtable (Java SE 21)*. <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Hashtable.html>
- Oracle. *BigDecimal (Java SE 21)*. <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html>
- Oracle. *Object.hashCode (Java SE 21)*. <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html#hashCode()>

Os fatos de API usados nos capítulos (fator de carga padrão 0,75, capacidade inicial padrão 16, aceitação de `null`, ausência de garantia de ordem no `HashMap`, lista duplamente encadeada do `LinkedHashMap`, sincronização do `Hashtable` e implementação do `HashSet` sobre um `HashMap`) estão nessas páginas.

O detalhe de implementação do OpenJDK citado em [Tabelas hash em Java](06-tabelas-hash-java.md), a mistura `h ^ (h >>> 16)` e a transformação de listas longas em árvore, não faz parte do contrato público dessa documentação. Ele descreve o JDK usado na prática e pode diferir em outra implementação da especificação.
