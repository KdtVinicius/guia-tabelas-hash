import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/**
 * Conta subarrays continuos cuja soma e K.
 * Se o prefixo ate o indice atual menos um prefixo anterior vale K,
 * o trecho entre os dois tem soma K. O mapa guarda quantas vezes cada prefixo apareceu.
 * O prefixo 0 entra com frequencia 1 para contar subarrays que comecam no indice 0.
 * Somatorio e resposta usam long: a soma dos elementos e a quantidade de subarrays
 * nao cabem em int nos limites do problema.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in), 1 << 16);
        int quantidade = Integer.parseInt(proxima(leitor));
        long alvo = Long.parseLong(proxima(leitor));

        Map<Long, Long> frequencia = new HashMap<>();
        frequencia.put(0L, 1L);

        long prefixo = 0;
        long resposta = 0;
        for (int i = 0; i < quantidade; i++) {
            prefixo += Long.parseLong(proxima(leitor));
            resposta += frequencia.getOrDefault(prefixo - alvo, 0L);
            frequencia.merge(prefixo, 1L, Long::sum);
        }
        System.out.println(resposta);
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
