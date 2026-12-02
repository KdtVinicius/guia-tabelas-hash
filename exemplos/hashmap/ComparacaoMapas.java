import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Mostra a diferenca de contrato entre HashMap, LinkedHashMap e Hashtable.
 * So a ordem do LinkedHashMap e verificada: HashMap e Hashtable nao prometem ordem de percurso.
 */
public class ComparacaoMapas {

    public static void main(String[] args) {
        Map<String, Integer> hashMap = new java.util.HashMap<>();
        Map<String, Integer> linked = new LinkedHashMap<>();
        Map<String, Integer> hashtable = new Hashtable<>();

        String[] chaves = {"c", "a", "b"};
        for (String chave : chaves) {
            hashMap.put(chave, chave.length());
            linked.put(chave, chave.length());
            hashtable.put(chave, chave.length());
        }
        linked.put("c", 9);

        System.out.println("=== Comparacao de mapas ===");
        System.out.println("HashMap (ordem nao garantida): " + juntar(hashMap));
        System.out.println("LinkedHashMap: " + juntar(linked));
        System.out.println("Hashtable (ordem nao garantida): " + juntar(hashtable));

        exigir("c a b".equals(juntar(linked)), "LinkedHashMap preserva a ordem de insercao");
        exigir(linked.get("c") == 9, "put de chave existente atualiza o valor");
        exigir(hashtable.get("a") == 1 && hashtable.size() == 3, "Hashtable devolve o valor associado");

        boolean rejeitouNulo = false;
        try {
            hashtable.put("x", null);
        } catch (NullPointerException excecao) {
            rejeitouNulo = true;
        }
        exigir(rejeitouNulo, "Hashtable rejeita valor null");

        hashMap.put(null, 0);
        exigir(hashMap.get(null) == 0, "HashMap aceita uma chave null");
        System.out.println("HashMap aceitou chave null. Hashtable rejeitou valor null.");
        System.out.println("Resultado: OK");
    }

    private static String juntar(Map<String, Integer> mapa) {
        StringBuilder texto = new StringBuilder();
        for (String chave : mapa.keySet()) {
            if (chave == null) {
                continue;
            }
            if (texto.length() > 0) {
                texto.append(' ');
            }
            texto.append(chave);
        }
        return texto.toString();
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new IllegalStateException(mensagem);
        }
    }
}
