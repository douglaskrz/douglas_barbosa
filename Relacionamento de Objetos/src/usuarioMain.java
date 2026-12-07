import java.time.LocalDate;

public class usuarioMain {

    public static void main(String[] args) {

        usuario u = new usuario(LocalDate.of(2000, 02, 25));

        if (u.determinarMaiorIdade()) {
            System.out.println("Usuário maior de idade");
        } else {
            System.out.println("Usuário menor de idade");
        }

    }
}