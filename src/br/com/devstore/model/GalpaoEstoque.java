package br.com.devstore.model;

public class GalpaoEstoque {

    private Produto[][] galpao;

    public GalpaoEstoque() {
        galpao = new Produto[16][4];
    }

    public boolean alocarProduto(Produto produto, int corredor, int prateleira) {

        if (corredor < 0 || corredor >= galpao.length ||
            prateleira < 0 || prateleira >= galpao[corredor].length) {
            return false;
        }

        if (galpao[corredor][prateleira] == null) {
            galpao[corredor][prateleira] = produto;
            return true;
        } else {
            return false;
        }
    }

    public void exibirMapaGalpao() {

        System.out.println("===== MAPA DO GALPÃO =====");

        for (int i = 0; i < galpao.length; i++) {

            System.out.print("Corredor " + i + ": ");

            for (int j = 0; j < galpao[i].length; j++) {

                if (galpao[i][j] == null) {
                    System.out.print("[LIVRE]");
                } else {
                    System.out.print("[OCUPADO]");
                }
            }

            System.out.println();
        }
    }

    public Produto getProdutoPosicao(int corredor, int prateleira) {
        return galpao[corredor][prateleira];
    }
    public Produto[][] getGalpao() {
    return galpao;
}
}