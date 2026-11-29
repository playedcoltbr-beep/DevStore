
package br.com.devstore.model;

public class Eletronico extends Produto {

    private int garantiaMeses;
    private String voltagem;
    private double imposto;

    public Eletronico(int codigo, String nome, double precoBase, int quantidade,
                     int garantiaMeses, String voltagem, double imposto) {

        super(codigo, nome, precoBase, quantidade);

        this.garantiaMeses = garantiaMeses;
        this.voltagem = voltagem;
        this.imposto = imposto;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    public String getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(String voltagem) {
        this.voltagem = voltagem;
    }

    public double getImposto() {
        return imposto;
    }

    public void setImposto(double imposto) {
        this.imposto = imposto;
    }

    @Override
    public double calcularPrecoFinal() {

        return getPrecoBase() +
                (getPrecoBase() * imposto / 100);
    }

    @Override
    public void gerarNotaFiscal() {

        System.out.println("===== NOTA FISCAL =====");
        System.out.println("Produto: " + getNome());
        System.out.println("Preço final: R$ " + calcularPrecoFinal());
        System.out.println("Quantidade: " + getQuantidade());
    }
}
