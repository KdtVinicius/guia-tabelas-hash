import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/**
 * Agrupa anagramas. A chave e a palavra com as letras ordenadas:
 * "roma", "amor" e "ramo" viram "amor". Cada grupo e ordenado, e os grupos
 * tambem, para a saida nao depender da ordem de chegada nem do HashMap.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in), 1 << 16);
        int quantidade = Integer.parseInt(proxima(leitor));

        Map<String, List<String>> grupos = new HashMap<>();
        for (int i = 0; i < quantidade; i++) {
            String palavra = proxima(leitor);
            char[] letras = palavra.toCharArray();
            Arrays.sort(letras);
            grupos.computeIfAbsent(new String(letras), chave -> new ArrayList<>()).add(palavra);
        }

        List<List<String>> ordenados = new ArrayList<>(grupos.values());
        for (List<String> grupo : ordenados) {
            grupo.sort(String::compareTo);
        }
        ordenados.sort((primeiro, segundo) -> {
            int limite = Math.min(primeiro.size(), segundo.size());
            for (int i = 0; i < limite; i++) {
                int comparacao = primeiro.get(i).compareTo(segundo.get(i));
                if (comparacao != 0) {
                    return comparacao;
                }
            }
            return Integer.compare(primeiro.size(), segundo.size());
        });

        StringBuilder saida = new StringBuilder();
        for (List<String> grupo : ordenados) {
            saida.append(String.join(" ", grupo)).append('\n');
        }
        System.out.print(saida);
    }

    private static StringTokenizer tokens;

    private static String proxima(BufferedReader leitor) throws IOException {
        while (tokens == null || !tokens.hasMoreTokens()) {
            String lida = leitor.readLine();
            if (lida == null) {
                throw new IllegalStateException("Entrada incompleta");
            }
            tokens = new StringTokenizer(lida);
        }
        return tokens.nextToken();
    }
}
