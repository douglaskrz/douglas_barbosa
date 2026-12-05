import java.util.Scanner;

public class exer07 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Informe a estação do ano");
        int estacao = input.nextInt();

        if (estacao == 1) {
            System.out.println(imprimirVerao());
        } else if (estacao == 2) {
            System.out.println(imprimirOutono());
        } else if (estacao == 3) {
            System.out.println(imprimirInverno());
        } else if (estacao == 4) {
            System.out.println(imprimirPrimavera());
        }

    }

    public static String imprimirVerao() {
        return "É verão";
    }

    public static String imprimirOutono() {
        return "É outono";
    }

    public static String imprimirInverno() {
        return "É inverno";
    }

    public static String imprimirPrimavera() {
        return "É primavera";
    }
}