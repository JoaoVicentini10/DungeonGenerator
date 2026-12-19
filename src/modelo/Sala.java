package modelo;

import java.util.ArrayList;
import java.util.List;

public class Sala {
	private int x;
	private int y;
    private int id;
    private TipoSala tipo;
    private List<Integer> vizinhos;

    public Sala(int id, TipoSala tipo) {
        this.id = id;
        this.tipo = tipo;
        this.vizinhos = new ArrayList<>();
    }
    
    public Sala(int id, TipoSala tipo, int x, int y) {
        this.id = id;
        this.tipo = tipo;
        this.x = x;
        this.y = y;
        this.vizinhos = new ArrayList<>();
    }

    public void adicionarVizinho(int idVizinho) {
        if (!vizinhos.contains(idVizinho)) {
            vizinhos.add(idVizinho);
        }
    }

    public int getId() {
        return id;
    }

    public TipoSala getTipo() {
        return tipo;
    }
    
    public int getX() { return x; }
    public int getY() { return y; }

    public List<Integer> getVizinhos() {
        return vizinhos;
    }
    
    public void setTipo(TipoSala tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Sala " + id + " [" + tipo + "] -> " + vizinhos;
    }
}