class Estudante {
    int matricula;
    String nome;

    public Estudante(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Matrícula: " + matricula + ", Nome: " + nome;
    }
}

public class SistemaBuscaEstudantes {

    // ---------- QuickSort ----------
    public static void quickSort(Estudante[] array, int inicio, int fim) {
        if (inicio < fim) {
            int pivoIndex = particionar(array, inicio, fim);
            quickSort(array, inicio, pivoIndex - 1);
            quickSort(array, pivoIndex + 1, fim);
        }
    }

    private static int particionar(Estudante[] array, int inicio, int fim) {
        Estudante pivo = array[fim];
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (array[j].matricula <= pivo.matricula) {
                i++;
                Estudante temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        Estudante temp = array[i + 1];
        array[i + 1] = array[fim];
        array[fim] = temp;

        return i + 1;
    }

    // ---------- Busca Binária Iterativa ----------
    public static int buscaBinariaIterativa(Estudante[] array, int chave, int[] comparacoes) {
        int inicio = 0, fim = array.length - 1;
        comparacoes[0] = 0;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            comparacoes[0]++;

            if (array[meio].matricula == chave) {
                return meio;
            } else if (chave < array[meio].matricula) {
                fim = meio - 1;
            } else {
                inicio = meio + 1;
            }
        }

        return -1; // não encontrado
    }

    // ---------- Busca Binária Recursiva ----------
    public static int buscaBinariaRecursiva(Estudante[] array, int chave, int inicio, int fim, int[] comparacoes) {
        if (inicio > fim) return -1;

        int meio = (inicio + fim) / 2;
        comparacoes[0]++;

        if (array[meio].matricula == chave) {
            return meio;
        } else if (chave < array[meio].matricula) {
            return buscaBinariaRecursiva(array, chave, inicio, meio - 1, comparacoes);
        } else {
            return buscaBinariaRecursiva(array, chave, meio + 1, fim, comparacoes);
        }
    }

    // ---------- Posição de Inserção ----------
    public static int encontrarPosicaoInsercao(Estudante[] array, int chave) {
        int inicio = 0, fim = array.length;

        while (inicio < fim) {
            int meio = (inicio + fim) / 2;
            if (array[meio].matricula < chave) {
                inicio = meio + 1;
            } else {
                fim = meio;
            }
        }

        return inicio;
    }

    // ---------- Programa Principal ----------
    public static void main(String[] args) {
        Estudante[] estudantes = {
            new Estudante(202, "Maria"),
            new Estudante(105, "João"),
            new Estudante(301, "Carlos"),
            new Estudante(150, "Ana"),
            new Estudante(210, "Bruna")
        };

        // Ordenar com QuickSort
        quickSort(estudantes, 0, estudantes.length - 1);

        System.out.println("📘 Estudantes ordenados por matrícula:");
        for (Estudante e : estudantes) {
            System.out.println(e);
        }

        // Matrícula a buscar
        int matriculaBusca = 210;
        int[] comparacoes = new int[1];

        // Busca Iterativa
        int posIter = buscaBinariaIterativa(estudantes, matriculaBusca, comparacoes);
        System.out.println("\n🔍 Busca Binária Iterativa:");
        if (posIter != -1) {
            System.out.println("Encontrado: " + estudantes[posIter]);
        } else {
            System.out.println("Estudante com matrícula " + matriculaBusca + " não encontrado.");
        }
        System.out.println("Comparações (iterativa): " + comparacoes[0]);

        // Busca Recursiva
        comparacoes[0] = 0;
        int posRec = buscaBinariaRecursiva(estudantes, matriculaBusca, 0, estudantes.length - 1, comparacoes);
        System.out.println("\n🔍 Busca Binária Recursiva:");
        if (posRec != -1) {
            System.out.println("Encontrado: " + estudantes[posRec]);
        } else {
            System.out.println("Estudante com matrícula " + matriculaBusca + " não encontrado.");
        }
        System.out.println("Comparações (recursiva): " + comparacoes[0]);

        // Posição de inserção
        int novaMatricula = 160;
        int posInsercao = encontrarPosicaoInsercao(estudantes, novaMatricula);
        System.out.println("\n📌 Posição de inserção para matrícula " + novaMatricula + ": " + posInsercao);
    }
}