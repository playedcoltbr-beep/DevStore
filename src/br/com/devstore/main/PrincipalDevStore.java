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

            opcao = lerInteiro(menu);

            switch (opcao) {

                case 1: {
                    int codigo = lerInteiro("Digite o código:");
                    if (codigo == -1) break;

                    String nome = lerTexto("Digite o nome:");
                    if (nome == null) break;

                    double preco = lerDouble("Digite o preço:");
                    if (preco == -1) break;

                    int quantidade = lerInteiro("Digite a quantidade:");
                    if (quantidade == -1) break;

                    String tamanho = lerTexto("Digite o tamanho:");
                    if (tamanho == null) break;

                    String material = lerTexto("Digite o material:");
                    if (material == null) break;

                    double desconto = lerDouble("Digite o desconto (%):");
                    if (desconto == -1) break;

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
                }

                case 2: {
                    int codigoBusca = lerInteiro("Digite o código do produto:");
                    if (codigoBusca == -1) break;

                    try {
                        Produto produtoEncontrado = estoque.buscarProdutoOuLancar(codigoBusca);
                        JOptionPane.showMessageDialog(null,
                                "Código: " + produtoEncontrado.getCodigo()
                                + "\nNome: " + produtoEncontrado.getNome()
                                + "\nPreço base: " + produtoEncontrado.getPrecoBase()
                                + "\nPreço final: " + produtoEncontrado.calcularPrecoFinal()
                                + "\nQuantidade: " + produtoEncontrado.getQuantidade());
                    } catch (CodigoInvalidoException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                    break;
                }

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
                                        + " meses\nVoltagem: " + e.getVoltagem();
                            }
                            lista += "\n----------------------\n";
                        }
                        JOptionPane.showMessageDialog(null, lista);
                    }
                    break;

                case 4: {
                    int codigoAlocacao = lerInteiro("Digite o código do produto:");
                    if (codigoAlocacao == -1) break;

                    Produto produtoAlocar = estoque.buscarProdutoPorCodigo(codigoAlocacao);
                    if (produtoAlocar == null) {
                        JOptionPane.showMessageDialog(null, "Produto não encontrado!");
                    } else {
                        int corredor = lerInteiro("Digite o corredor (0 a 15):");
                        if (corredor == -1) break;

                        int prateleira = lerInteiro("Digite a prateleira (0 a 3):");
                        if (prateleira == -1) break;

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
                }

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

                case 8: {
                    int codEletronico = lerInteiro("Digite o código:");
                    if (codEletronico == -1) break;

                    String nomeEletronico = lerTexto("Digite o nome:");
                    if (nomeEletronico == null) break;

                    double precoEletronico = lerDouble("Digite o preço:");
                    if (precoEletronico == -1) break;

                    int quantidadeEletronico = lerInteiro("Digite a quantidade:");
                    if (quantidadeEletronico == -1) break;

                    int garantia = lerInteiro("Digite os meses de garantia:");
                    if (garantia == -1) break;

                    String voltagem = lerTexto("Digite a voltagem:");
                    if (voltagem == null) break;

                    double imposto = lerDouble("Digite o imposto (%):");
                    if (imposto == -1) break;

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
                }

                case 9: {
                    int codigoRemover = lerInteiro(
                            "Digite o código do produto que deseja remover:");
                    if (codigoRemover == -1) break;

                    if (estoque.removerProduto(codigoRemover)) {
                        arquivo.salvarEstoque(estoque, galpao);
                        JOptionPane.showMessageDialog(null,
                                "Produto removido com sucesso!");
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Produto não encontrado!");
                    }
                    break;
                }

                case 0:
                    arquivo.salvarEstoque(estoque, galpao);
                    JOptionPane.showMessageDialog(null,
                            "Encerrando DevStore.");
                    break;

                case -1:
                    // Cancelamento do menu: encerra a repetição.
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opção inválida!");
            }

        } while (opcao != 0 && opcao != -1);
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(mensagem);
            if (entrada == null) return -1;

            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Digite um número inteiro válido!");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(mensagem);
            if (entrada == null) return -1;

            try {
                return Double.parseDouble(entrada.trim().replace(",", "."));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Digite um valor numérico válido!");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(mensagem);
            if (entrada == null) return null;

            if (!entrada.trim().isEmpty()) {
                return entrada.trim();
            }

            JOptionPane.showMessageDialog(null,
                    "Este campo não pode ficar vazio!");
        }
    }
}
