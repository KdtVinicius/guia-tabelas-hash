import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Cadastro de produtos indexado pelo identificador.
 * A chave do HashMap é o código do produto; o valor é o objeto com nome e preço.
 * O HashMap não promete ordem de percurso, então a listagem ordena os códigos só na hora de imprimir.
 */
public class CadastroProdutos {

    static final class Produto {
        private final int id;
        private String nome;
        private BigDecimal preco;

        Produto(int id, String nome, String preco) {
            this.id = id;
            this.nome = nome;
            this.preco = new BigDecimal(preco).setScale(2, RoundingMode.HALF_UP);
        }

        int getId() {
            return id;
        }

        String getNome() {
            return nome;
        }

        BigDecimal getPreco() {
            return preco;
        }

        void atualizar(String nome, String preco) {
            this.nome = nome;
            this.preco = new BigDecimal(preco).setScale(2, RoundingMode.HALF_UP);
        }

        @Override
        public boolean equals(Object outro) {
            if (!(outro instanceof Produto produto)) {
                return false;
            }
            return id == produto.id
                    && nome.equals(produto.nome)
                    && preco.compareTo(produto.preco) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, nome, preco);
        }

        @Override
        public String toString() {
            return id + " - " + nome + " - R$ " + preco.toPlainString();
        }
    }

    public static void main(String[] args) {
        Map<Integer, Produto> estoque = new HashMap<>();

        cadastrar(estoque, new Produto(101, "Teclado Mecanico", "249.90"));
        cadastrar(estoque, new Produto(205, "Mouse Optico", "89.50"));
        cadastrar(estoque, new Produto(307, "Monitor 24 pol", "899.00"));
        cadastrar(estoque, new Produto(412, "Headset", "199.00"));

        Produto mouse = consultar(estoque, 205);
        exigir(mouse != null && mouse.getNome().equals("Mouse Optico"), "consulta do produto 205");
        exigir(consultar(estoque, 999) == null, "produto 999 nao esta cadastrado");

        atualizar(estoque, 205, "Mouse Optico", "79.90");
        mouse = consultar(estoque, 205);
        exigir(mouse != null && mouse.getPreco().compareTo(new BigDecimal("79.90")) == 0,
                "preco atualizado");

        exigir(estoque.containsKey(307), "containsKey encontra 307");
        exigir(!estoque.containsKey(999), "containsKey nao encontra 999");
        exigir(estoque.containsValue(new Produto(307, "Monitor 24 pol", "899.00")),
                "containsValue percorre os valores");

        Produto ausente = estoque.getOrDefault(999, new Produto(999, "Produto inexistente", "0.00"));
        exigir(ausente.getNome().equals("Produto inexistente"), "getOrDefault devolve o padrao");

        exigir(remover(estoque, 412), "remocao do headset");
        exigir(!estoque.containsKey(412), "412 saiu do mapa");
        exigir(estoque.size() == 3, "restam tres produtos");

        System.out.println("=== Cadastro de produtos ===");
        listar(estoque);
        System.out.println("Quantidade: " + estoque.size());
        System.out.println("Vazio: " + estoque.isEmpty());

        estoque.clear();
        exigir(estoque.isEmpty() && estoque.size() == 0, "clear esvazia o mapa");
        System.out.println("Quantidade apos clear: " + estoque.size());
        System.out.println("Vazio apos clear: " + estoque.isEmpty());
        System.out.println("Resultado: OK");
    }

    private static void cadastrar(Map<Integer, Produto> estoque, Produto produto) {
        estoque.put(produto.getId(), produto);
        System.out.println("Cadastrado: " + produto);
    }

    private static Produto consultar(Map<Integer, Produto> estoque, int id) {
        Produto encontrado = estoque.get(id);
        if (encontrado == null) {
            System.out.println("Consulta " + id + ": nao encontrado");
        } else {
            System.out.println("Consulta " + id + ": " + encontrado);
        }
        return encontrado;
    }

    private static void atualizar(Map<Integer, Produto> estoque, int id, String nome, String preco) {
        Produto produto = estoque.get(id);
        if (produto == null) {
            throw new IllegalStateException("Nao ha produto " + id + " para atualizar");
        }
        produto.atualizar(nome, preco);
        System.out.println("Atualizado: " + produto);
    }

    private static boolean remover(Map<Integer, Produto> estoque, int id) {
        Produto removido = estoque.remove(id);
        System.out.println("Removido: " + (removido == null ? "nao encontrado" : removido));
        return removido != null;
    }

    private static void listar(Map<Integer, Produto> estoque) {
        List<Integer> codigos = new ArrayList<>(estoque.keySet());
        codigos.sort(Integer::compareTo);
        for (int codigo : codigos) {
            System.out.println(estoque.get(codigo));
        }
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new IllegalStateException(mensagem);
        }
    }
}
