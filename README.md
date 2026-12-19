# DungeonGeneratorGLC

Gerador procedural de dungeons em Java com visualização 2D em grade (Java Swing), baseado em uma Gramática Livre de Contexto (GLC) e busca em largura (BFS) para posicionamento do Boss.

## Regras de geração
- **Estrutura base:** `spawn` -> `6 a 10 salas de combate` + `1 sala especial (Loja ou Tesouro)` + `1 Boss`.
- **Expansão em grade 2D (`11x11`):** Random Walk a partir do `SPAWN` central, conectando salas vizinhas.
- **Posicionamento do Boss:** cálculo de distância via **BFS** a partir do `SPAWN`, com desempate pela distância Manhattan no grid para evitar que o Boss fique visualmente colado no início.

## Estrutura do projeto
- `modelo/` — `TipoSala`, `Sala` (com coordenadas `x, y` e lista de vizinhos) e `GrafoDungeon`.
- `gerador/` — `GeradorMapa` (expansão em grade + BFS).
- `visual/` — `PainelDungeon` (renderização em Swing com grade, corredores e cores por tipo de sala).
- `main/` — `Main` (janela principal com botão para gerar novas dungeons).

## Como executar
Abra o projeto no Eclipse (JDK 21) ou compile via terminal:
```bash
javac -d bin src/module-info.java src/modelo/*.java src/gerador/*.java src/visual/*.java src/main/*.java
java -p bin -m DungeonGeneratorGLC/main.Main