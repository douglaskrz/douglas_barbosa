
import java.util.Scanner;

    public class exer01 {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.println("Informe a estação do ano");
            int estacao = input.nextInt();

            if (estacao == 1) {

                imprimirVerao();

            } else if (estacao == 2) {

                imprimirOutono();

            } else if (estacao == 3) {

                imprimirInverno();

            } else if (estacao == 4) {

                imprimirPrimavera();
            }

        }

        public static void imprimirVerao() {
            System.out.println("É verão");
        }


        public static void imprimirOutono() {
            System.out.println("É outono");
        }

        public static void imprimirInverno() {
            System.out.println("É inverno");
        }

        public static void imprimirPrimavera() {
            System.out.println("É primavera");
        }
    }

