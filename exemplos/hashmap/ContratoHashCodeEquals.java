import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Demonstra o contrato entre hashCode e equals dentro de um HashMap.
 * O mapa escolhe o balde pelo hashCode e, dentro do balde, usa equals para achar a chave.
 */
public class ContratoHashCodeEquals {

    /** Chave consistente: os dois metodos usam a matricula. */
    static final class Aluno {
        private final String matricula;
        private final String nome;

        Aluno(String matricula, String nome) {
            this.matricula = matricula;
            this.nome = nome;
        }

        @Override
        public boolean equals(Object outro) {
            if (!(outro instanceof Aluno aluno)) {
                return false;
            }
            return matricula.equals(aluno.matricula);
        }

        @Override
        public int hashCode() {
            return Objects.hash(matricula);
        }
    }

    /**
     * equals olha a matricula e hashCode olha outro campo.
     * Os dois objetos de teste usam a mesma matricula e dispersoes 1 e 2,
     * que caem em baldes diferentes de um HashMap com capacidade 16.
     */
    static final class AlunoInconsistente {
        private final String matricula;
        private final int dispersao;

        AlunoInconsistente(String matricula, int dispersao) {
            this.matricula = matricula;
            this.dispersao = dispersao;
        }

        @Override
        public boolean equals(Object outro) {
            if (!(outro instanceof AlunoInconsistente aluno)) {
                return false;
            }
            return matricula.equals(aluno.matricula);
        }

        @Override
        public int hashCode() {
            return dispersao;
        }
    }

    /** hashCode constante forca colisao. equals ainda separa as chaves dentro do balde. */
    static final class ChaveComHashFixo {
        private final String id;

        ChaveComHashFixo(String id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object outro) {
            if (!(outro instanceof ChaveComHashFixo chave)) {
                return false;
            }
            return id.equals(chave.id);
        }

        @Override
        public int hashCode() {
            return 42;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== hashCode e equals ===");

        Map<Aluno, String> notas = new HashMap<>();
        Aluno ana = new Aluno("2023001", "Ana");
        Aluno mesmaMatricula = new Aluno("2023001", "Ana Paula");
        notas.put(ana, "9.5");

        exigir(ana.hashCode() == mesmaMatricula.hashCode(), "iguais precisam ter o mesmo hashCode");
        exigir("9.5".equals(notas.get(mesmaMatricula)), "outra instancia igual encontra a nota");
        System.out.println("Busca com outra instancia de mesma matricula: " + notas.get(mesmaMatricula));

        Map<AlunoInconsistente, String> quebrado = new HashMap<>();
        AlunoInconsistente original = new AlunoInconsistente("2023001", 1);
        AlunoInconsistente copia = new AlunoInconsistente("2023001", 2);
        quebrado.put(original, "9.5");
        exigir(original.equals(copia), "equals considera as matriculas iguais");
        exigir(original.hashCode() != copia.hashCode(), "hashCode usa um campo que equals ignora");
        exigir(quebrado.get(copia) == null, "o mapa procura a copia em outro balde");
        exigir("9.5".equals(quebrado.get(original)), "a instancia inserida ainda e encontrada");
        System.out.println("Busca da copia inconsistente: " + quebrado.get(copia));
        System.out.println("Busca da instancia original: " + quebrado.get(original));

        Map<ChaveComHashFixo, String> colisoes = new HashMap<>();
        ChaveComHashFixo primeira = new ChaveComHashFixo("a");
        ChaveComHashFixo segunda = new ChaveComHashFixo("b");
        exigir(primeira.hashCode() == segunda.hashCode(), "as duas chaves colidem de proposito");
        colisoes.put(primeira, "primeiro");
        colisoes.put(segunda, "segundo");
        exigir("primeiro".equals(colisoes.get(new ChaveComHashFixo("a"))), "equals resolve a colisao de a");
        exigir("segundo".equals(colisoes.get(new ChaveComHashFixo("b"))), "equals resolve a colisao de b");
        System.out.println("Colisao forçada, busca de a: " + colisoes.get(new ChaveComHashFixo("a")));
        System.out.println("Colisao forçada, busca de b: " + colisoes.get(new ChaveComHashFixo("b")));
        System.out.println("Resultado: OK");
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new IllegalStateException(mensagem);
        }
    }
}
