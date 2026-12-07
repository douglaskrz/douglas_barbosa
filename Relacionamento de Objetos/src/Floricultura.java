import java.util.ArrayList;
import java.util.List;

public class Floricultura {

    private List<Flor> flores;

    public Floricultura() {
        flores = new ArrayList<Flor>();
    }


    public void adicionarFlor(Flor f) {
        flores.add(f);
    }


    public List<Flor> pesquisarFlores(String nomeCliente) {
        List<Flor> floresPesquisa = new ArrayList<Flor>();
        for (Flor f : flores) {
            if (f.getNomeCliente().equals(nomeCliente)) {
                floresPesquisa.add(f);
            }
        }
        return floresPesquisa;
    }
}