package main;

import gerador.GeradorMapa;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import modelo.Sala;
import visual.PainelDungeon;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GeradorMapa gerador = new GeradorMapa();
            Sala[][] mapaInicial = gerador.gerarMapa();

            JFrame janela = new JFrame("Dungeon Generator - Mapa 2D");
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setSize(650, 680);
            janela.setLocationRelativeTo(null); // centraliza na tela

            PainelDungeon painel = new PainelDungeon(mapaInicial);
            JButton botaoGerar = new JButton("Gerar Nova Dungeon");

            botaoGerar.addActionListener(e -> {
                Sala[][] novoMapa = gerador.gerarMapa();
                painel.setGrid(novoMapa);
            });

            janela.setLayout(new BorderLayout());
            janela.add(painel, BorderLayout.CENTER);
            janela.add(botaoGerar, BorderLayout.SOUTH);
            janela.setVisible(true);
        });
    }
}