package br.com.devstore.main;

import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;
import br.com.devstore.model.Eletronico;
import br.com.devstore.model.GalpaoEstoque;
import br.com.devstore.service.GerenciadorEstoque;
import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.repository.GerenciadorArquivo;

import javax.swing.JOptionPane;

public class PrincipalDevStore {

    public static void main(String[] args) {

        GerenciadorEstoque estoque = new GerenciadorEstoque();
        GalpaoEstoque galpao = new GalpaoEstoque();
        GerenciadorArquivo arquivo = new GerenciadorArquivo();

        arquivo.carregarEstoque(estoque, galpao);

        int opcao;

        do {

            String menu = """
                    ===== DEVSTORE =====

                    1 - Cadastrar Vestuário
                    2 - Buscar Produto
                    3 - Listar Produtos
                    4 - Alocar produto no galpão
                    5 - Exibir mapa do galpão
                    6 - Ordenar produtos por preço
                    7 - Ordenar produtos por nome
                    8 - Cadastrar Eletrônico
                    9 - Remover Produto
                    0 - Sair

                    Escolha uma opção:
                    """;

            opcao = Integer.parseInt(
                    JOptionPane.showInputDialog(menu)
            );

            switch (opcao) {

                case 1:

                    int codigo = Integer.parseInt(
                            JOptionPane.showInputDialog("Digite o código:")
                    );

                    String nome = JOptionPane.showInputDialog("Digite o nome:");

                    double preco = Double.parseDouble(
                            JOptionPane.showInputDialog("Digite o preço:")
                    );

                    int quantidade = Integer.parseInt(
                            JOptionPane.showInputDialog("Digite a quantidade:")
                    );

                    String tamanho = JOptionPane.showInputDialog("Digite o tamanho:");

                    String material = JOptionPane.showInputDialog("Digite o material:");

                    double desconto = Double.parseDouble(
                            JOptionPane.showInputDialog("Digite o desconto (%):")
                    );

                    Vestuario vestuario = new Vestuario(
                            codigo, nome, preco, quantidade,
                            tamanho, material, desconto
                    );

                    try {

                        estoque.cadastrarProduto(vestuario);

                        arquivo.salvarEstoque(estoque, galpao);

                        JOptionPane.showMessageDialog(null,
                                "Produto cadastrado com sucesso!");

                    } catch (CodigoInvalidoException | EstoqueEsgotadoException e) {

                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }

                    break;

               case 2:

    int codigoBusca = Integer.parseInt(
            JOptionPane.showInputDialog("Digite o código do produto:")
    );

    try {

        Produto produtoEncontrado =
                estoque.buscarProdutoOuLancar(codigoBusca);

        JOptionPane.showMessageDialog(null,
                "Código: " + produtoEncontrado.getCodigo() +
                "\nNome: " + produtoEncontrado.getNome() +
                "\nPreço base: " + produtoEncontrado.getPrecoBase() +
                "\nPreço final: " + produtoEncontrado.calcularPrecoFinal() +
                "\nQuantidade: " + produtoEncontrado.getQuantidade()
        );

    } catch (CodigoInvalidoException e) {

        JOptionPane.showMessageDialog(null, e.getMessage());
    }

    break;

                case 3:

                    if (estoque.getProdutos().isEmpty()) {

                        JOptionPane.showMessageDialog(null, "Estoque vazio!");

                    } else {

                        String lista = "";

                        for (Produto p : estoque.getProdutos()) {

                            lista += "Código: " + p.getCodigo()
                                    + "\nNome: " + p.getNome()
                                    + "\nPreço final: R$ " + p.calcularPrecoFinal()
                                    + "\nQuantidade: " + p.getQuantidade();

                            if (p instanceof Vestuario) {

                                Vestuario v = (Vestuario) p;

                                lista += "\nTamanho: " + v.getTamanho()
                                        + "\nMaterial: " + v.getMaterial();
                            }

                            if (p instanceof Eletronico) {

                                Eletronico e = (Eletronico) p;

                                lista += "\nGarantia: " + e.getGarantiaMeses()
                                        + " meses"
                                        + "\nVoltagem: " + e.getVoltagem();
                            }

                            lista += "\n----------------------\n";
                        }

                        JOptionPane.showMessageDialog(null, lista);
                    }

                    break;

                case 4:

                    int codigoAlocacao = Integer.parseInt(
                            JOptionPane.showInputDialog("Digite o código do produto:")
                    );

                    Produto produtoAlocar =
                            estoque.buscarProdutoPorCodigo(codigoAlocacao);

                    if (produtoAlocar == null) {

                        JOptionPane.showMessageDialog(null,
                                "Produto não encontrado!");

                    } else {

                        int corredor = Integer.parseInt(
                                JOptionPane.showInputDialog("Digite o corredor (0 a 15):")
                        );

                        int prateleira = Integer.parseInt(
                                JOptionPane.showInputDialog("Digite a prateleira (0 a 3):")
                        );

                        if (galpao.alocarProduto(produtoAlocar, corredor, prateleira)) {

                            arquivo.salvarEstoque(estoque, galpao);

                            JOptionPane.showMessageDialog(null,
                                    "Produto alocado com sucesso!");

                        } else {

                            JOptionPane.showMessageDialog(null,
                                    "Posição inválida ou já ocupada!");
                        }
                    }

                    break;

                case 5:

                    galpao.exibirMapaGalpao();

                    JOptionPane.showMessageDialog(null,
                            "Mapa exibido no console do VS Code.");

                    break;

                case 6:

                    estoque.ordenarPorPreco();

                    JOptionPane.showMessageDialog(null,
                            "Produtos ordenados por preço!");

                    break;

                case 7:

                    estoque.ordenarPorNome();

                    JOptionPane.showMessageDialog(null,
                            "Produtos ordenados por nome!");

                    break;

                case 8:

                    int codEletronico = Integer.parseInt(
                            JOptionPane.showInputDialog("Digite o código:")
                    );

                    String nomeEletronico = JOptionPane.showInputDialog("Digite o nome:");

                    double precoEletronico = Double.parseDouble(
                            JOptionPane.showInputDialog("Digite o preço:")
                    );

                    int quantidadeEletronico = Integer.parseInt(
                            JOptionPane.showInputDialog("Digite a quantidade:")
                    );

                    int garantia = Integer.parseInt(
                            JOptionPane.showInputDialog("Digite os meses de garantia:")
                    );

                    String voltagem = JOptionPane.showInputDialog("Digite a voltagem:");

                    double imposto = Double.parseDouble(
                            JOptionPane.showInputDialog("Digite o imposto (%):")
                    );

                    Eletronico eletronico = new Eletronico(
                            codEletronico, nomeEletronico, precoEletronico,
                            quantidadeEletronico, garantia, voltagem, imposto
                    );

                    try {

                        estoque.cadastrarProduto(eletronico);

                        arquivo.salvarEstoque(estoque, galpao);

                        JOptionPane.showMessageDialog(null,
                                "Eletrônico cadastrado com sucesso!");

                    } catch (CodigoInvalidoException | EstoqueEsgotadoException e) {

                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }

                    break;

                case 9:

                    int codigoRemover = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Digite o código do produto que deseja remover:")
                    );

                    if (estoque.removerProduto(codigoRemover)) {

                        arquivo.salvarEstoque(estoque, galpao);

                        JOptionPane.showMessageDialog(null,
                                "Produto removido com sucesso!");

                    } else {

                        JOptionPane.showMessageDialog(null,
                                "Produto não encontrado!");
                    }

                    break;

                case 0:

                    arquivo.salvarEstoque(estoque, galpao);

                    JOptionPane.showMessageDialog(null,
                            "Encerrando DevStore.");

                    break;

                default:

                    JOptionPane.showMessageDialog(null,
                            "Opção inválida!");
            }

        } while (opcao != 0);
    }
}