import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;

/**
 * Conta palavras ignorando maiusculas e minusculas e imprime em ordem alfabetica.
 * A chave do mapa e a forma em minusculas. A primeira grafia lida e a que aparece na saida.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in), 1 << 16);
        int quantidade = Integer.parseInt(proxima(leitor));

        Map<String, Integer> frequencia = new HashMap<>();
        Map<String, String> exibicao = new HashMap<>();

        for (int i = 0; i < quantidade; i++) {
            String original = proxima(leitor);
            String chave = original.toLowerCase(Locale.ROOT);
            frequencia.merge(chave, 1, Integer::sum);
            exibicao.putIfAbsent(chave, original);
        }

        List<String> chaves = new ArrayList<>(frequencia.keySet());
        chaves.sort(String::compareTo);

        StringBuilder saida = new StringBuilder();
        for (String chave : chaves) {
            saida.append(exibicao.get(chave)).append(": ").append(frequencia.get(chave)).append('\n');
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
