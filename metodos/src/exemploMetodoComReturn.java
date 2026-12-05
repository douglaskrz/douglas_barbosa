public class exemploMetodoComReturn {

    public static double somarNumeros(int num1, int num2) {

        return num1 + num2;


    }

    public static void main(String[] args) {

        double soma = somarNumeros(10, 2);

        System.out.println(soma);

        System.out.println(somarNumeros(5, 4));
    }
}
