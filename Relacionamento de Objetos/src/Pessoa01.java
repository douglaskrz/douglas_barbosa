import java.time.LocalDate;
import java.time.Period;

public class Pessoa01 {

    private String nome;
    private LocalDate dataNascimento;



    public Pessoa01(String nome, LocalDate dataNascimento) {
        setNome(nome);
        setDataNascimento(dataNascimento);
    }

    public String getNome() {
        return nome;
    }

    public int obterIdade() {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data nascimento inválida");
        }
        this.dataNascimento = dataNascimento;
    }



    @Override
    public String toString() {
        return "Pessoa [nome=" + nome + ", dataNascimento=" + dataNascimento + "]";
    }
}