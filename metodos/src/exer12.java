import java.util.Scanner;

public class exer12 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Insira a palavra");
        String palavra = input.next();

        System.out.println(obterCaractere(palavra));

    }

    public static char obterCaractere(String palavra) {
      return palavra.length() % 2 == 0 ? palavra.charAt(0) : palavra.charAt(1);
    }

}