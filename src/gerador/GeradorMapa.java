package gerador;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import modelo.Sala;
import modelo.TipoSala;

public class GeradorMapa {
    public static final int TAMANHO_GRID = 11;
    private final Random random = new Random();

    private final int[][] DIRS = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

    public Sala[][] gerarMapa() {
        Sala[][] grid = new Sala[TAMANHO_GRID][TAMANHO_GRID];
        List<Sala> salasCriadas = new ArrayList<>();

        int cx = TAMANHO_GRID / 2;
        int cy = TAMANHO_GRID / 2;

        Sala spawn = new Sala(0, TipoSala.SPAWN, cx, cy);
        grid[cx][cy] = spawn;
        salasCriadas.add(spawn);

        int totalCombates = 6 + random.nextInt(5);
        int totalExtras = totalCombates + 2;

        int idAtual = 1;
        for (int i = 0; i < totalExtras; i++) {
            boolean colocou = false;

            while (!colocou) {
                Sala base = salasCriadas.get(random.nextInt(salasCriadas.size()));
                int[] d = DIRS[random.nextInt(4)];
                int nx = base.getX() + d[0];
                int ny = base.getY() + d[1];

                if (nx >= 0 && nx < TAMANHO_GRID && ny >= 0 && ny < TAMANHO_GRID && grid[nx][ny] == null) {
                    Sala nova = new Sala(idAtual++, TipoSala.COMBATE, nx, ny);
                    grid[nx][ny] = nova;

                    base.adicionarVizinho(nova.getId());
                    nova.adicionarVizinho(base.getId());

                    salasCriadas.add(nova);
                    colocou = true;
                }
            }
        }

        Map<Integer, Integer> distancias = calcularDistanciasBFS(salasCriadas, spawn);

        Sala boss = null;
        int maiorDistBFS = -1;
        int maiorDistGrid = -1;

        for (Sala s : salasCriadas) {
            if (s == spawn) continue;

            int distBFS = distancias.get(s.getId());
            int distGrid = Math.abs(s.getX() - spawn.getX()) + Math.abs(s.getY() - spawn.getY());

            if (distGrid <= 1) continue;

            if (distBFS > maiorDistBFS || (distBFS == maiorDistBFS && distGrid > maiorDistGrid)) {
                maiorDistBFS = distBFS;
                maiorDistGrid = distGrid;
                boss = s;
            }
        }

        if (boss == null) {
            for (Sala s : salasCriadas) {
                if (s == spawn) continue;
                int distBFS = distancias.get(s.getId());
                if (distBFS > maiorDistBFS) {
                    maiorDistBFS = distBFS;
                    boss = s;
                }
            }
        }

        if (boss != null) {
            boss.setTipo(TipoSala.BOSS);
        }

        List<Sala> candidatasEspecial = new ArrayList<>();
        for (Sala s : salasCriadas) {
            if (s.getTipo() == TipoSala.COMBATE) {
                candidatasEspecial.add(s);
            }
        }
        if (!candidatasEspecial.isEmpty()) {
            Sala especial = candidatasEspecial.get(random.nextInt(candidatasEspecial.size()));
            especial.setTipo(random.nextBoolean() ? TipoSala.LOJA : TipoSala.TESOURO);
        }

        return grid;
    }

    private Map<Integer, Integer> calcularDistanciasBFS(List<Sala> salas, Sala inicio) {
        Map<Integer, Sala> porId = new HashMap<>();
        for (Sala s : salas) {
            porId.put(s.getId(), s);
        }

        Map<Integer, Integer> distancias = new HashMap<>();
        Queue<Sala> fila = new LinkedList<>();

        distancias.put(inicio.getId(), 0);
        fila.add(inicio);

        while (!fila.isEmpty()) {
            Sala atual = fila.poll();
            int distAtual = distancias.get(atual.getId());

            for (int idVizinho : atual.getVizinhos()) {
                if (!distancias.containsKey(idVizinho)) {
                    distancias.put(idVizinho, distAtual + 1);
                    fila.add(porId.get(idVizinho));
                }
            }
        }

        return distancias;
    }
}