public class foguete {
    public class Foguete {
        private String nome;
        private float combustivel_restante;
        private float carga_maxima;
        private String status;
        private Satelite satelitecarregado;
        private float temperatura;
        public Foguete (String nome ,float combustivel_inicial, float
                carga_maxima, float temperatura){
            this.nome = nome;
            this.combustivel_restante = combustivel_inicial;
            this.carga_maxima = carga_maxima;
            this.status = "Em órbita";
            this.satelitecarregado = null;
            this.temperatura = 33.0f;

        }
        public void abastecer (float quantidade) {
            if (quantidade > 0) {
                this.combustivel_restante += quantidade;
                System.out.printf("%s Abastecido. Combústivel atual: %.1f t%n", nome, combustivel_restante);
            }
        }
        public boolean lancar() {
            if (combustivel_restante < 50) {
                System.out.printf("Falha no lançamento de %s: Combustível insuficiente!%n", nome);
                status = "Falha";
                return false;
            }
            if (temperatura < 10 || temperatura > 30) {
                System.out.printf("Cuidado, temperatura fora da regularidade pode haver danos na estrutura");
            }
            if (satelitecarregado == null) {
                System.out.printf("%s não tem satelite carregado!%n",

                        nome);
            }
            combustivel_restante -= 60;
            status = "Em órbita";
            satelitecarregado.setStatus("Em órbita");
            System.out.printf("Lançamento bem sucedido! %s levou %s a orbita.%n", nome, satelitecarregado.getNome());
            return true;
        }
        public void setSatelitecarregado(Satelite satelitecarregado) {

            this.satelitecarregado=satelitecarregado;
        }

        public void relatorio(){
            System.out.printf("Foguete %s!Combustivel: %.1f! Status:%s Carga maxima:%.0f kg! Temperatura: %.1fc°%n",nome,combustivel_restante,status,carga_maxima,temperatura);
        }
        public String getNome(){return nome;}
        public String getStatus(){return status;}
    }
}
