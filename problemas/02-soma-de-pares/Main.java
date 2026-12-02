import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/**
 * Procura o par de indices (i, j), com i menor que j, cuja soma e o alvo.
 * O par escolhido tem o menor j possivel e, entre esses, o menor i.
 * O mapa guarda o menor indice ja visto de cada valor. A primeira vez que o
 * complemento aparece, durante a varredura da esquerda para a direita, e a resposta.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in), 1 << 16);
        int quantidade = Integer.parseInt(proxima(leitor));
        long[] valores = new long[quantidade];
        for (int i = 0; i < quantidade; i++) {
            valores[i] = Long.parseLong(proxima(leitor));
        }
        long alvo = Long.parseLong(proxima(leitor));

        Map<Long, Integer> menorIndice = new HashMap<>();
        for (int j = 0; j < quantidade; j++) {
            long complemento = alvo - valores[j];
            Integer i = menorIndice.get(complemento);
            if (i != null) {
                System.out.println(i + " " + j);
                return;
            }
            menorIndice.putIfAbsent(valores[j], j);
        }
        System.out.println("IMPOSSIVEL");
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
