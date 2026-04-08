import java.util.ArrayList;
import java.util.List;

public class CentrodeControle {

    public class CentroControle {
        private List<foguete.Foguete> Foguetes;
        private List<Satelite> Satelites;
        public CentroControle() {
            this.Foguetes = new ArrayList<>();
            this.Satelites = new ArrayList<>();
        }
        public void adicionarFoguete(foguete.Foguete foguete) {
            Foguetes.add(foguete);
        }
        public void adicinarSatelite(Satelite satelite) {
            Satelites.add(satelite);
        }

        private Satelite buscarSatelites(String nomeSatelite){
            for (Satelite s : Satelites) {
                if
                (s.getNome().trim().equalsIgnoreCase(nomeSatelite.trim())) {

                    return s;
                }
            }
            return null;
        }
        public void statusMissao() {
            System.out.println("Foguete");
            for (foguete.Foguete f : Foguetes) {
                f.relatorio();
            }
            System.out.println("\nSatélite");
            for (Satelite s : Satelites) {
                s.relatorio();
            }
        }
        private foguete.Foguete buscarFoguete(String nome) {
            for (foguete.Foguete f : Foguetes) {
                if (f.getNome().trim().equalsIgnoreCase(nome.trim())) {
                    return f;
                }
            }
            return null;
        }
        public void iniciarMissao(String nomeFoguete, String
                nomeSatelite) {
            foguete.Foguete foguete = buscarFoguete(nomeFoguete);
            Satelite satelite = buscarSatelites(nomeSatelite);
            if (foguete == null || satelite == null) {
                System.out.println("Foguete ou satelite nao encontrado");
                return;
            }

            foguete.setSatelitecarregado(satelite);
            System.out.printf("Missao iniciada %s carregando %s%n", nomeFoguete, nomeSatelite);
            foguete.lancar();
        }
    }
            }

