import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/**
 * Historico de compras indexado pelo identificador.
 * O valor e BigDecimal, lido da string de entrada, para nao usar double em dinheiro.
 * A consulta imprime o identificador e o valor com duas casas, ou NAO ENCONTRADO.
 */
public class Main {

    static final class Compra {
        private final long identificador;
        private final BigDecimal valor;

        Compra(long identificador, BigDecimal valor) {
            this.identificador = identificador;
            this.valor = valor.setScale(2, RoundingMode.HALF_UP);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in), 1 << 16);
        int operacoes = Integer.parseInt(proxima(leitor));
        Map<Long, Compra> historico = new HashMap<>();
        StringBuilder saida = new StringBuilder();

        for (int i = 0; i < operacoes; i++) {
            int tipo = Integer.parseInt(proxima(leitor));
            long identificador = Long.parseLong(proxima(leitor));
            if (tipo == 1) {
                BigDecimal valor = new BigDecimal(proxima(leitor));
                historico.put(identificador, new Compra(identificador, valor));
            } else {
                Compra compra = historico.get(identificador);
                if (compra == null) {
                    saida.append("NAO ENCONTRADO\n");
                } else {
                    saida.append(compra.identificador)
                            .append(' ')
                            .append(compra.valor.toPlainString())
                            .append('\n');
                }
            }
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
