
package br.com.devstore.model;

import br.com.devstore.interfaces.Promocional;

public class Vestuario extends Produto implements Promocional {

    private String tamanho;
    private String material;
    private double descontoPromocional;

    public Vestuario(int codigo, String nome, double precoBase, int quantidade,
                    String tamanho, String material, double descontoPromocional) {

        super(codigo, nome, precoBase, quantidade);

        this.tamanho = tamanho;
        this.material = material;
        this.descontoPromocional = descontoPromocional;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public double getDescontoPromocional() {
        return descontoPromocional;
    }

    public void setDescontoPromocional(double descontoPromocional) {
        this.descontoPromocional = descontoPromocional;
    }

    @Override
    public double aplicarCupomDesconto(double percentual) {

        double preco = calcularPrecoFinal();

        return preco - (preco * percentual / 100);
    }

    @Override
    public double calcularPrecoFinal() {

        return getPrecoBase() -
                (getPrecoBase() * descontoPromocional / 100);
    }

    @Override
    public void gerarNotaFiscal() {

        System.out.println("===== NOTA FISCAL =====");
        System.out.println("Produto: " + getNome());
        System.out.println("Preço final: R$ " + calcularPrecoFinal());
        System.out.println("Quantidade: " + getQuantidade());
    }
}
