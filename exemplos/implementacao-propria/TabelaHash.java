import java.util.Iterator;
import java.util.LinkedList;

/**
 * Tabela hash didatica com encadeamento separado.
 * Cada posicao do vetor e uma LinkedList de pares. A funcao hash e
 * floorMod(chave, capacidade), que coincide com chave % capacidade para chaves
 * nao negativas e sempre devolve um indice entre 0 e capacidade - 1.
 * A estrutura nao usa HashMap nem HashSet.
 */
public class TabelaHash {

    private static final class Entrada {
        private final int chave;
        private String valor;

        private Entrada(int chave, String valor) {
            this.chave = chave;
            this.valor = valor;
        }
    }

    private final LinkedList<Entrada>[] baldes;
    private final int capacidade;
    private int quantidade;

    @SuppressWarnings({"unchecked", "rawtypes"})
    public TabelaHash(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade precisa ser positiva");
        }
        this.capacidade = capacidade;
        this.baldes = (LinkedList<Entrada>[]) new LinkedList[capacidade];
        for (int i = 0; i < capacidade; i++) {
            baldes[i] = new LinkedList<>();
        }
    }

    /**
     * Escolhe a lista da chave. floorMod evita indice negativo quando a chave e negativa.
     */
    public int calcularIndice(int chave) {
        return Math.floorMod(chave, capacidade);
    }

    /**
     * Insere o par ou atualiza o valor se a chave ja estiver na lista do indice.
     * Nao cria uma segunda entrada para a mesma chave.
     */
    public void inserir(int chave, String valor) {
        LinkedList<Entrada> lista = baldes[calcularIndice(chave)];
        for (Entrada entrada : lista) {
            if (entrada.chave == chave) {
                entrada.valor = valor;
                return;
            }
        }
        lista.add(new Entrada(chave, valor));
        quantidade++;
    }

    /** Devolve o valor da chave, ou null se ela nao estiver na lista do indice. */
    public String buscar(int chave) {
        for (Entrada entrada : baldes[calcularIndice(chave)]) {
            if (entrada.chave == chave) {
                return entrada.valor;
            }
        }
        return null;
    }

    /** Remove a chave da lista do indice. Devolve false quando a chave nao existe. */
    public boolean remover(int chave) {
        Iterator<Entrada> iterador = baldes[calcularIndice(chave)].iterator();
        while (iterador.hasNext()) {
            if (iterador.next().chave == chave) {
                iterador.remove();
                quantidade--;
                return true;
            }
        }
        return false;
    }

    public int tamanho() {
        return quantidade;
    }

    /** Mostra cada indice e a lista encadeada daquele balde, inclusive os vazios. */
    public void exibir() {
        for (int indice = 0; indice < capacidade; indice++) {
            StringBuilder linha = new StringBuilder();
            linha.append(indice).append(" -> ");
            if (baldes[indice].isEmpty()) {
                linha.append("vazia");
            } else {
                boolean primeiro = true;
                for (Entrada entrada : baldes[indice]) {
                    if (!primeiro) {
                        linha.append(" -> ");
                    }
                    linha.append('[').append(entrada.chave).append(" | ").append(entrada.valor).append(']');
                    primeiro = false;
                }
            }
            System.out.println(linha);
        }
    }

    public static void main(String[] args) {
        TabelaHash tabela = new TabelaHash(10);

        exigir(tabela.calcularIndice(15) == 5, "15 cai no indice 5");
        exigir(tabela.calcularIndice(25) == 5, "25 cai no indice 5");
        exigir(tabela.calcularIndice(35) == 5, "35 cai no indice 5");
        exigir(tabela.calcularIndice(-15) == 5, "floorMod(-15, 10) tambem e 5");

        tabela.inserir(15, "quinze");
        tabela.inserir(25, "vinte e cinco");
        tabela.inserir(35, "trinta e cinco");
        tabela.inserir(101, "cento e um");
        exigir(tabela.tamanho() == 4, "quatro chaves distintas");

        System.out.println("=== Colisao de 15, 25 e 35 no indice 5 ===");
        tabela.exibir();

        tabela.inserir(15, "quinze atualizado");
        exigir(tabela.tamanho() == 4, "atualizar a chave 15 nao duplica");
        exigir("quinze atualizado".equals(tabela.buscar(15)), "busca devolve o valor novo");
        exigir("vinte e cinco".equals(tabela.buscar(25)), "25 continua na lista da colisao");
        exigir("trinta e cinco".equals(tabela.buscar(35)), "35 continua na lista da colisao");
        exigir(tabela.buscar(99) == null, "chave ausente");

        exigir(tabela.remover(25), "remove 25 da lista do indice 5");
        exigir(tabela.buscar(25) == null, "25 nao e mais encontrado");
        exigir("trinta e cinco".equals(tabela.buscar(35)), "35 permanece apos a remocao do vizinho");
        exigir(!tabela.remover(25), "remover de novo devolve false");
        exigir(tabela.tamanho() == 3, "a remocao diminui a quantidade");

        tabela.inserir(-15, "menos quinze");
        exigir("menos quinze".equals(tabela.buscar(-15)), "chave negativa no mesmo balde de 15");

        System.out.println("=== Depois de atualizar 15, remover 25 e inserir -15 ===");
        System.out.println("Quantidade: " + tabela.tamanho());
        tabela.exibir();
        System.out.println("Resultado: OK");
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new IllegalStateException(mensagem);
        }
    }
}
