
public class exer01 {

    public static void main(String[] args) {

        retangulo r1 = new retangulo(5, 4);
        retangulo r2 = new retangulo(18, 1);

        formasGeometricas f1 = new formasGeometricas();

        f1.adicionarRetangulo(r1);
        f1.adicionarRetangulo(r2);

        System.out.println(f1.obterRetanguloMaiorArea());
        System.out.println(f1.obterRetanguloMaiorPerimetro());

    }

}