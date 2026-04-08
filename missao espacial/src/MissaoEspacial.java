public class MissaoEspacial {
    public static void main(String[] args) {
        CentroControle controle = new CentroControle();

        // criar foguetes
        Foguete falcon = new Foguete("Ney_C26", 80.0f, 20000.0f, 33.0f);
        Foguete atlas = new Foguete("Atlas-PR", 120.0f, 150000.0f, 10.0f);

        // criar satélites
        Satelite s1 = new Satelite("SateliteBrasil", 850.0f, "LEO");
        Satelite s2 = new Satelite("Comms-BR", 1200.0f, "GEO");

        // criar luas
        Lua lua1 = new Lua("Lua_A");
        Lua lua2 = new Lua("Lua_B");

        // adicionar luas ao satélite
        s1.adicionarLua(lua1);
        s1.adicionarLua(lua2);

        // adicionar foguetes e satélites ao controle
        controle.adicionarFoguete(falcon);
        controle.adicionarFoguete(atlas);
        controle.adicinarSatelite(s1);
        controle.adicinarSatelite(s2);

        // mostrar status
        controle.statusMissao();
    }
}
