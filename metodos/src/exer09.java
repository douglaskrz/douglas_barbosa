import java.util.Scanner;

public class exer09 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Informe o número");
        int numero = input.nextInt();

        System.out.println(determinarParOuImpar(numero));

    }

    public static boolean determinarParOuImpar(int numero) {
        return numero % 2 == 0;
    }
}