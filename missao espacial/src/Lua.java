public class Lua {
        private String nome;

        public Lua(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public void relatorio() {
            System.out.println("Lua: " + nome);
        }
    }
}
