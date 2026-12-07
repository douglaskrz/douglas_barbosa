import java.time.LocalDate;
import java.time.Period;

public class exemploDatas {
    public static void main(String[] args) {

        LocalDate hoje = LocalDate.now();
        System.out.println(hoje); // Exibe a data de hoje no formato ISO (ex: 2026-11-17)

        LocalDate dataNascimentoHenrique = LocalDate.of(2001, 10, 11); // 11 de outubro de 2001
        LocalDate dataNascimentoDiogo = LocalDate.of(2003, 4, 2); // 2 de abril de 2003

        if (dataNascimentoDiogo.isAfter(dataNascimentoHenrique)) {
            System.out.println("Diogo é mais novo");
        } else {
            System.out.println("Henrique é mais novo");
        }

        int idadeDiogo = Period.between(dataNascimentoDiogo, hoje).getYears();
        System.out.println("O Diogo tem " + idadeDiogo + " anos");
    }
}