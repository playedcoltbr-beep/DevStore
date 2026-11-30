package br.com.devstore.repository;

import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;
import br.com.devstore.model.Eletronico;
import br.com.devstore.model.GalpaoEstoque;
import br.com.devstore.service.GerenciadorEstoque;
import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.exception.EstoqueEsgotadoException;

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class GerenciadorArquivo {

    private String caminhoArquivo = "dados/estoque_devstore.txt";

    public void salvarEstoque(GerenciadorEstoque estoque,
                             GalpaoEstoque galpao) {

        try (BufferedWriter escritor =
                new BufferedWriter(new FileWriter(caminhoArquivo))) {

            // Salvar produtos
            for (Produto p : estoque.getProdutos()) {

                String linha;

                if (p instanceof Vestuario) {

                    Vestuario v = (Vestuario) p;

                    linha = "V;" + v.getCodigo()
                            + ";" + v.getNome()
                            + ";" + v.getPrecoBase()
                            + ";" + v.getQuantidade()
                            + ";" + v.getTamanho()
                            + ";" + v.getMaterial()
                            + ";" + v.getDescontoPromocional();

                } else if (p instanceof Eletronico) {

                    Eletronico e = (Eletronico) p;

                    linha = "E;" + e.getCodigo()
                            + ";" + e.getNome()
                            + ";" + e.getPrecoBase()
                            + ";" + e.getQuantidade()
                            + ";" + e.getGarantiaMeses()
                            + ";" + e.getVoltagem()
                            + ";" + e.getImposto();

                } else {
                    continue;
                }

                escritor.write(linha);
                escritor.newLine();
            }

            // Salvar posições ocupadas no galpão
            Produto[][] mapa = galpao.getGalpao();

            for (int i = 0; i < mapa.length; i++) {
                for (int j = 0; j < mapa[i].length; j++) {

                    if (mapa[i][j] != null) {

                        escritor.write("A;"
                                + mapa[i][j].getCodigo()
                                + ";" + i
                                + ";" + j);

                        escritor.newLine();
                    }
                }
            }

        } catch (IOException e) {

            System.out.println("Erro ao salvar estoque: " + e.getMessage());
        }
    }

    public void carregarEstoque(GerenciadorEstoque estoque,
                               GalpaoEstoque galpao) {

        try (BufferedReader leitor =
                new BufferedReader(new FileReader(caminhoArquivo))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split(";");

                // Carregar vestuário
                if (dados[0].equals("V")) {

                    Vestuario v = new Vestuario(
                            Integer.parseInt(dados[1]),
                            dados[2],
                            Double.parseDouble(dados[3]),
                            Integer.parseInt(dados[4]),
                            dados[5],
                            dados[6],
                            Double.parseDouble(dados[7])
                    );

                    estoque.cadastrarProduto(v);

                // Carregar eletrônico
                } else if (dados[0].equals("E")) {

                    Eletronico e = new Eletronico(
                            Integer.parseInt(dados[1]),
                            dados[2],
                            Double.parseDouble(dados[3]),
                            Integer.parseInt(dados[4]),
                            Integer.parseInt(dados[5]),
                            dados[6],
                            Double.parseDouble(dados[7])
                    );

                    estoque.cadastrarProduto(e);

                // Restaurar posições do galpão
                } else if (dados[0].equals("A")) {

                    int codigo = Integer.parseInt(dados[1]);
                    int corredor = Integer.parseInt(dados[2]);
                    int prateleira = Integer.parseInt(dados[3]);

                    Produto produto =
                            estoque.buscarProdutoPorCodigo(codigo);

                    if (produto != null) {
                        galpao.alocarProduto(produto, corredor, prateleira);
                    }
                }
            }

        } catch (IOException e) {

            System.out.println("Arquivo de estoque ainda não existe.");

        } catch (CodigoInvalidoException | EstoqueEsgotadoException e) {

            System.out.println("Erro ao carregar produto: " + e.getMessage());
        }
    }
}