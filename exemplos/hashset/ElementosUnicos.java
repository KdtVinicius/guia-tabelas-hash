import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Remove duplicatas de uma sequencia usando HashSet.
 * O conjunto guarda cada valor uma unica vez: add de um elemento ja presente devolve false
 * e deixa o conjunto como estava. A ordem interna nao faz parte do contrato, por isso
 * a impressao ordena uma lista separada.
 */
public class ElementosUnicos {

    public static void main(String[] args) {
        int[] valores = {4, 1, 7, 1, 4, 9, 7, 3};
        Set<Integer> unicos = new HashSet<>();

        System.out.println("=== Elementos unicos ===");
        System.out.print("Entrada:");
        for (int valor : valores) {
            boolean entrou = unicos.add(valor);
            System.out.print(" " + valor + (entrou ? "(novo)" : "(repetido)"));
        }
        System.out.println();

        exigir(unicos.size() == 5, "cinco valores distintos");
        exigir(unicos.contains(1) && unicos.contains(3) && unicos.contains(4)
                && unicos.contains(7) && unicos.contains(9), "contem os cinco valores");
        exigir(!unicos.contains(2), "2 nao foi inserido");
        exigir(!unicos.add(4), "add de duplicata devolve false");
        exigir(unicos.size() == 5, "duplicata nao aumenta size");

        List<Integer> ordenados = new ArrayList<>(unicos);
        ordenados.sort(Integer::compareTo);
        System.out.println("Unicos em ordem crescente: " + ordenados);
        System.out.println("Quantidade: " + unicos.size());
        System.out.println("Vazio: " + unicos.isEmpty());

        exigir(unicos.remove(9), "remove devolve true quando o elemento existe");
        exigir(!unicos.contains(9) && unicos.size() == 4, "9 saiu do conjunto");
        exigir(!unicos.remove(9), "segunda remocao devolve false");

        unicos.clear();
        exigir(unicos.isEmpty() && unicos.size() == 0, "clear esvazia o conjunto");
        System.out.println("Quantidade apos clear: " + unicos.size());
        System.out.println("Vazio apos clear: " + unicos.isEmpty());
        System.out.println("Resultado: OK");
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new IllegalStateException(mensagem);
        }
    }
}
