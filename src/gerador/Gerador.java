package gerador;

import java.util.Random;
import modelo.GrafoDungeon;
import modelo.TipoSala;

public class Gerador {
    private Random random;

    public Gerador() {
        this.random = new Random();
    }

    public GrafoDungeon gerarDungeon() {
        GrafoDungeon grafo = new GrafoDungeon();

        int anterior = grafo.adicionarSala(TipoSala.SPAWN);

        anterior = gerarBlocoCombates(grafo, anterior);

        TipoSala especial = sortearEspecial();
        int idEspecial = grafo.adicionarSala(especial);
        grafo.conectar(anterior, idEspecial);
        anterior = idEspecial;

        anterior = gerarBlocoCombates(grafo, anterior);

        int idBoss = grafo.adicionarSala(TipoSala.BOSS);
        grafo.conectar(anterior, idBoss);

        return grafo;
    }

    private int gerarBlocoCombates(GrafoDungeon grafo, int anterior) {
        int quantidade = 3 + random.nextInt(3);

        for (int i = 0; i < quantidade; i++) {
            int idCombate = grafo.adicionarSala(TipoSala.COMBATE);
            grafo.conectar(anterior, idCombate);
            anterior = idCombate;
        }

        return anterior;
    }

    private TipoSala sortearEspecial() {
        return random.nextBoolean() ? TipoSala.LOJA : TipoSala.TESOURO;
    }
}