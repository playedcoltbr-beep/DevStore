
package br.com.devstore.model;

import br.com.devstore.interfaces.Vendavel;

public abstract class Produto implements Vendavel {

    private int codigo;
    private String nome;
    private double precoBase;
    private int quantidade;

    public Produto(int codigo, String nome, double precoBase, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.precoBase = precoBase;
        this.quantidade = quantidade;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public abstract double calcularPrecoFinal();
}
