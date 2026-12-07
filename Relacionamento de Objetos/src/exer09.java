import java.time.LocalDate;

public class exer09 {
    public static void main(String[] args) {

        Pessoa01 p1 = new Pessoa01("Carlos", LocalDate.of(2005, 10, 25));
        Pessoa01 p2 = new Pessoa01("Maria", LocalDate.of(2004, 8, 27));

        Familia f1 = new Familia();

        f1.adicionarPessoa(p1);
        f1.adicionarPessoa(p2);

        System.out.println(f1.encontrarPessoaMaisVelha());
    }
}