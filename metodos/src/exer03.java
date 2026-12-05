import java.util.Scanner;

public class exer03 {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.println("Insira o número");
            int numero = input.nextInt();

            imprimir20Numeros(numero);

        }

        public static void imprimir20Numeros(int num) {

            for (int i = num; i <= num + 20; i++) {

                System.out.println(i);
            }

        }
}

