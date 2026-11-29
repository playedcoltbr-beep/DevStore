
package br.com.devstore.service;

import br.com.devstore.model.Produto;
import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.exception.EstoqueEsgotadoException;

import java.util.ArrayList;

public class GerenciadorEstoque {

    private ArrayList<Produto> produtos;

    public GerenciadorEstoque() {
        produtos = new ArrayList<>();
    }

    public void cadastrarProduto(Produto produto)
            throws CodigoInvalidoException, EstoqueEsgotadoException {

        if (produto.getCodigo() <= 0) {
            throw new CodigoInvalidoException("O código deve ser maior que zero!");
        }

        if (buscarProdutoPorCodigo(produto.getCodigo()) != null) {
            throw new CodigoInvalidoException("Esse código já está cadastrado!");
        }

        if (produto.getQuantidade() <= 0) {
            throw new EstoqueEsgotadoException(
                    "Não é possível cadastrar um produto sem estoque!"
            );
        }

        produtos.add(produto);
    }

    public Produto buscarProdutoPorCodigo(int codigo) {

        for (Produto produto : produtos) {

            if (produto.getCodigo() == codigo) {
                return produto;
            }
        }

        return null;
    }
    public Produto buscarProdutoOuLancar(int codigo)
        throws CodigoInvalidoException {

    Produto produto = buscarProdutoPorCodigo(codigo);

    if (produto == null) {
        throw new CodigoInvalidoException(
                "Produto não encontrado para o código: " + codigo
        );
    }

    return produto;
}

    public boolean removerProduto(int codigo) {

        Produto produto = buscarProdutoPorCodigo(codigo);

        if (produto != null) {
            produtos.remove(produto);
            return true;
        }

        return false;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public int tamanhoEstoque() {
        return produtos.size();
    }

    public void ordenarPorPreco() {

        for (int i = 0; i < produtos.size() - 1; i++) {

            for (int j = 0; j < produtos.size() - 1 - i; j++) {

                if (produtos.get(j).calcularPrecoFinal() >
                    produtos.get(j + 1).calcularPrecoFinal()) {

                    Produto temporario = produtos.get(j);

                    produtos.set(j, produtos.get(j + 1));
                    produtos.set(j + 1, temporario);
                }
            }
        }
    }

    public void ordenarPorNome() {

        for (int i = 0; i < produtos.size() - 1; i++) {

            int menor = i;

            for (int j = i + 1; j < produtos.size(); j++) {

                if (produtos.get(j).getNome().compareToIgnoreCase(
                    produtos.get(menor).getNome()) < 0) {

                    menor = j;
                }
            }

            Produto temporario = produtos.get(i);

            produtos.set(i, produtos.get(menor));
            produtos.set(menor, temporario);
        }
    }
}
