package visual;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import modelo.Sala;
import modelo.TipoSala;

public class PainelDungeon extends JPanel {
    private Sala[][] grid;

    public PainelDungeon(Sala[][] grid) {
        this.grid = grid;
        setBackground(Color.BLACK); // 1. fundo totalmente preto
    }

    public void setGrid(Sala[][] grid) {
        this.grid = grid;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (grid == null) return;

        Graphics2D g2 = (Graphics2D) g;
        int n = grid.length;
        int celula = Math.min(getWidth(), getHeight()) / (n + 1);
        int offsetX = (getWidth() - (celula * n)) / 2;
        int offsetY = (getHeight() - (celula * n)) / 2;

        // 3. salas quase grudadas (90% da célula; pode testar 0.92 ou 0.94)
        int tamSala = (int) (celula * 0.90);
        int margemSala = (celula - tamSala) / 2;

        // 2. Desenha a grade (grid) discreta no fundo
        g2.setColor(new Color(40, 40, 40));
        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i <= n; i++) {
            int x = offsetX + i * celula;
            int y = offsetY + i * celula;
            // Linhas verticais
            g2.drawLine(x, offsetY, x, offsetY + n * celula);
            // Linhas horizontais
            g2.drawLine(offsetX, y, offsetX + n * celula, y);
        }

        // 3. Desenha os corredores entre salas vizinhas no grid
        g2.setColor(new Color(180, 180, 195));
        g2.setStroke(new BasicStroke(8));
        for (int x = 0; x < n; x++) {
            for (int y = 0; y < n; y++) {
                Sala s = grid[x][y];
                if (s == null) continue;

                int cx1 = offsetX + x * celula + celula / 2;
                int cy1 = offsetY + y * celula + celula / 2;

                if (x + 1 < n && grid[x + 1][y] != null && s.getVizinhos().contains(grid[x + 1][y].getId())) {
                    g2.drawLine(cx1, cy1, cx1 + celula, cy1);
                }
                if (y + 1 < n && grid[x][y + 1] != null && s.getVizinhos().contains(grid[x][y + 1].getId())) {
                    g2.drawLine(cx1, cy1, cx1, cy1 + celula);
                }
            }
        }

        // 4. Desenha os quadrados das salas
        for (int x = 0; x < n; x++) {
            for (int y = 0; y < n; y++) {
                Sala s = grid[x][y];
                if (s == null) continue;

                int px = offsetX + x * celula + margemSala;
                int py = offsetY + y * celula + margemSala;

                g2.setColor(corPorTipo(s.getTipo()));
                g2.fillRect(px, py, tamSala, tamSala);

                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2));
                g2.drawRect(px, py, tamSala, tamSala);

                String letra = String.valueOf(s.getTipo().name().charAt(0));
                int w = g2.getFontMetrics().stringWidth(letra);
                g2.drawString(letra, px + (tamSala - w) / 2, py + (tamSala / 2) + 5);
            }
        }
    }

    private Color corPorTipo(TipoSala tipo) {
        return switch (tipo) {
            case SPAWN -> new Color(76, 175, 80);    // verde
            case COMBATE -> new Color(96, 108, 128); // cinza
            case LOJA -> new Color(255, 193, 7);     // amarelo
            case TESOURO -> new Color(33, 150, 243); // azul
            case BOSS -> new Color(244, 67, 54);     // vermelho
        };
    }
}