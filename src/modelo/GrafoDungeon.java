package modelo;

import java.util.ArrayList;
import java.util.List;

public class GrafoDungeon {
    private List<Sala> salas;

    public GrafoDungeon() {
        this.salas = new ArrayList<>();
    }

    public int adicionarSala(TipoSala tipo) {
        int id = salas.size();
        salas.add(new Sala(id, tipo));
        return id;
    }

    public void conectar(int idA, int idB) {
        if (idA == idB) return;

        Sala salaA = salas.get(idA);
        Sala salaB = salas.get(idB);

        salaA.adicionarVizinho(idB);
        salaB.adicionarVizinho(idA);
    }

    public List<Sala> getSalas() {
        return salas;
    }

    public void imprimir() {
        for (Sala s : salas) {
            System.out.println(s);
        }
    }
}