import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Conta quantas vezes cada palavra aparece.
 * getOrDefault evita o null que get devolveria para uma palavra ainda nao vista:
 * a primeira ocorrencia parte de 0 e passa a valer 1.
 */
public class FrequenciaPalavras {

    public static void main(String[] args) {
        String[] palavras = {"Java", "Python", "Java", "C", "Python", "Java", "PHP", "C"};
        Map<String, Integer> frequencia = new HashMap<>();

        System.out.println("=== Frequencia de palavras ===");
        for (String palavra : palavras) {
            String chave = palavra.toLowerCase(Locale.ROOT);
            int vezes = frequencia.getOrDefault(chave, 0);
            frequencia.put(chave, vezes + 1);
            System.out.println(palavra + " -> " + chave + " agora vale " + frequencia.get(chave));
        }

        Integer ausente = frequencia.get("ruby");
        int padrao = frequencia.getOrDefault("ruby", 0);
        System.out.println("get(\"ruby\"): " + ausente);
        System.out.println("getOrDefault(\"ruby\", 0): " + padrao);

        exigir(frequencia.get("java") == 3, "Java aparece 3 vezes");
        exigir(frequencia.get("python") == 2, "Python aparece 2 vezes");
        exigir(frequencia.get("c") == 2, "C aparece 2 vezes");
        exigir(frequencia.get("php") == 1, "PHP aparece 1 vez");
        exigir(ausente == null, "get de chave ausente devolve null");
        exigir(padrao == 0, "getOrDefault de chave ausente devolve o padrao");

        System.out.println("--- Contagem em ordem alfabetica da chave ---");
        List<String> chaves = new ArrayList<>(frequencia.keySet());
        chaves.sort(String::compareTo);
        for (String chave : chaves) {
            System.out.println(chave + ": " + frequencia.get(chave));
        }
        System.out.println("Resultado: OK");
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new IllegalStateException(mensagem);
        }
    }
}
