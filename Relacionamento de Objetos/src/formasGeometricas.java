import java.util.ArrayList;
import java.util.List;

    public class formasGeometricas {

        private List<retangulo> retangulos;

        public formasGeometricas() {
            retangulos = new ArrayList<retangulo>();
        }

        public void adicionarRetangulo(retangulo r) {
            retangulos.add(r);
        }

        public retangulo obterRetanguloMaiorArea() {
            double maiorArea = Double.MIN_VALUE;
            retangulo retanguloMaiorArea = null;

            for (retangulo r : retangulos) {
                if (r.calcularArea() > maiorArea) {
                    maiorArea = r.calcularArea();
                    retanguloMaiorArea = r;
                }
            }
            return retanguloMaiorArea;
        }

        public retangulo obterRetanguloMaiorPerimetro() {
            double maiorPerimetro = Double.MIN_VALUE;
            retangulo retanguloMaiorPerimetro = null;

            for (retangulo r : retangulos) {
                if (r.calcularPerimetro() > maiorPerimetro) {
                    maiorPerimetro = r.calcularPerimetro();
                    retanguloMaiorPerimetro = r;
                }
            }
            return retanguloMaiorPerimetro;
        }
    }
