public class classePrincipal {

    public static void main(String[] args) {


        veiculo v1 = new veiculo("Honda", "Civic", "XXX1X11", 2010, 45000);
        veiculo v2 = new veiculo("Mazda", "Mx3", "aaaaaaa", 1997, 50000);
        veiculo v3 = new veiculo("Volkswagen", "Gol Polo", "KGB-1A11", 2020, 68000.0);
        veiculo v4 = new veiculo("Hyundai", "HB20 Sense", "QWE-4C32", 2024, 85000.0);
        veiculo v5 = new veiculo("Fiat", "Argo Drive", "JKL-0F98", 2019, 20000.0);

        concessionaria c1 = new concessionaria();

        c1.adicionarVeiculo(v1);
        c1.adicionarVeiculo(v2);

        System.out.println(c1.obterVeiculoMaisBarato());

        concessionaria c2 = new concessionaria();

        c2.adicionarVeiculo(v3);
        c2.adicionarVeiculo(v4);
        c2.adicionarVeiculo(v5);

        System.out.println(c2.obterVeiculoMaisBarato());

    }

}