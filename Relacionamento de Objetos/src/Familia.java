import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Familia {

    private List<Pessoa01> listaPessoas;

    public Familia() {
        listaPessoas = new ArrayList<Pessoa01>();
    }

    public void adicionarPessoa(Pessoa01 p) {
        listaPessoas.add(p);
    }

    public Pessoa encontrarPessoaMaisVelha() {
        LocalDate dataMaisVelha = LocalDate.now();
        Pessoa pessoaMaisVelha = null;

        for (Pessoa01 p : listaPessoas) {
            if (p.getDataNascimento().isBefore(dataMaisVelha)) {
                dataMaisVelha = p.getDataNascimento();
                pessoaMaisVelha = p;
            }
        }
        return pessoaMaisVelha;
    }
}