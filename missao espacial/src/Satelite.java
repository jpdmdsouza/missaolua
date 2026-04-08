import java.util.ArrayList;

public class Satelite {
    private String nome;
    private float massa;
    private String orbitaAlvo;
    private float energia;
    private String Status;

    private ArrayList<Lua> luas;  // lista de luas

    // método construtor
    public Satelite(String nome, float massa, String orbitaAlvo) {
        this.nome = nome;
        this.massa = massa;
        this.orbitaAlvo = orbitaAlvo;
        this.Status = "Em solo";
        this.energia = 100;
        this.luas = new ArrayList<>();  // inicializa a lista de luas
    }

    // método para adicionar lua
    public void adicionarLua(Lua lua) {
        luas.add(lua);
    }

    // método para listar as luas
    public void listarLuas() {
        System.out.println("Luas de " + nome + ":");
        for (Lua lua : luas) {
            System.out.println("- " + lua.getNome());
        }
    }

    // restante do seu código Satelite...

    public void relatorio() {
        System.out.printf("Satélite %s | Massa: %.0f kg | Órbita: %s | Energia: %.1f%% | Status: %s %n",
                nome, massa, orbitaAlvo, energia, Status);
        listarLuas();  // mostrar as luas no relatório
    }

    // getters e setters ...
}

