// Classe Produto que representa o produto com código e nome
class Produto {
    int codigo;
    String nome;

    public Produto(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }
}

// Classe Nodo que representa cada nó da árvore binária de busca
class Nodo {
    Produto produto;
    Nodo esquerda, direita;

    public Nodo(Produto produto) {
        this.produto = produto;
        this.esquerda = null;
        this.direita = null;
    }
}

// Classe ArvoreBinariaDeBusca que implementa a árvore binária de busca (BST)
class ArvoreBinariaDeBusca {
    private Nodo raiz;

    public ArvoreBinariaDeBusca() {
        this.raiz = null;
    }

    // Função de inserção de produto na árvore
    public void inserir(Produto produto) {
        if (raiz == null) {
            raiz = new Nodo(produto);
        } else {
            inserirRecursivo(raiz, produto);
        }
    }

    private void inserirRecursivo(Nodo nodo, Produto produto) {
        if (produto.codigo < nodo.produto.codigo) {
            if (nodo.esquerda == null) {
                nodo.esquerda = new Nodo(produto);
            } else {
                inserirRecursivo(nodo.esquerda, produto);
            }
        } else if (produto.codigo > nodo.produto.codigo) {
            if (nodo.direita == null) {
                nodo.direita = new Nodo(produto);
            } else {
                inserirRecursivo(nodo.direita, produto);
            }
        }
        // Caso o código seja igual, não fazemos nada para evitar duplicação
    }

    // Função para buscar um produto pelo código
    public Produto buscar(int codigo) {
        return buscarRecursivo(raiz, codigo);
    }

    private Produto buscarRecursivo(Nodo nodo, int codigo) {
        if (nodo == null) {
            return null; // Produto não encontrado
        }
        if (codigo == nodo.produto.codigo) {
            return nodo.produto;
        } else if (codigo < nodo.produto.codigo) {
            return buscarRecursivo(nodo.esquerda, codigo);
        } else {
            return buscarRecursivo(nodo.direita, codigo);
        }
    }

    // Função para listar os produtos em ordem crescente de código
    public void listarEmOrdem() {
        listarEmOrdemRecursivo(raiz);
    }

    private void listarEmOrdemRecursivo(Nodo nodo) {
        if (nodo != null) {
            listarEmOrdemRecursivo(nodo.esquerda);
            System.out.println("Código: " + nodo.produto.codigo + ", Nome: " + nodo.produto.nome);
            listarEmOrdemRecursivo(nodo.direita);
        }
    }

    // Função para encontrar o produto com o maior código
    public Produto encontrarMaiorCodigo() {
        if (raiz == null) {
            return null; // Árvore vazia
        }
        return encontrarMaiorCodigoRecursivo(raiz);
    }

    private Produto encontrarMaiorCodigoRecursivo(Nodo nodo) {
        if (nodo.direita == null) {
            return nodo.produto;
        }
        return encontrarMaiorCodigoRecursivo(nodo.direita);
    }

    // Função para encontrar o produto com o menor código
    public Produto encontrarMenorCodigo() {
        if (raiz == null) {
            return null; // Árvore vazia
        }
        return encontrarMenorCodigoRecursivo(raiz);
    }

    private Produto encontrarMenorCodigoRecursivo(Nodo nodo) {
        if (nodo.esquerda == null) {
            return nodo.produto;
        }
        return encontrarMenorCodigoRecursivo(nodo.esquerda);
    }
}

// Classe principal para testar o sistema
public class CatalogoProdutos {
    public static void main(String[] args) {
        // Criando a árvore binária de busca
        ArvoreBinariaDeBusca catalogo = new ArvoreBinariaDeBusca();

        // Inserindo produtos
        catalogo.inserir(new Produto(5, "maça"));
        catalogo.inserir(new Produto(1, "banana"));
        catalogo.inserir(new Produto(3, "laranja"));
        catalogo.inserir(new Produto(4, "kiwi"));
        catalogo.inserir(new Produto(2, "uva"));

        // Listando produtos em ordem crescente de código
        System.out.println("Produtos em ordem crescente de código:");
        catalogo.listarEmOrdem();

        // (BUSCANDO O PRODUTO PELO CÓDIGO)
        int codigoBusca = 5;
        Produto produtoEncontrado = catalogo.buscar(codigoBusca);
        if (produtoEncontrado != null) {
            System.out.println("\nProduto encontrado: Código " + produtoEncontrado.codigo + ", Nome: " + produtoEncontrado.nome);
        } else {
            System.out.println("\nProduto com código " + codigoBusca + " não encontrado.");
        }

        // Encontrando o produto com o maior código
        Produto produtoMaiorCodigo = catalogo.encontrarMaiorCodigo();
        if (produtoMaiorCodigo != null) {
            System.out.println("\nProduto com maior código: Código " + produtoMaiorCodigo.codigo + ", Nome: " + produtoMaiorCodigo.nome);
        } else {
            System.out.println("\nÁrvore vazia.");
        }

        // Encontrando o produto com o menor código
        Produto produtoMenorCodigo = catalogo.encontrarMenorCodigo();
        if (produtoMenorCodigo != null) {
            System.out.println("\nProduto com menor código: Código " + produtoMenorCodigo.codigo + ", Nome: " + produtoMenorCodigo.nome);
        } else {
            System.out.println("\nÁrvore vazia.");
        }
    }
}