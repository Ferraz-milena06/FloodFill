package floodfill.estruturas;

import floodfill.model.Pixel;

public class Pilha {
    private Pixel[] elementos;
    private int topo;

    public Pilha(int capacidade) {
        elementos = new Pixel[capacidade];
        topo = -1;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public void empilhar(Pixel p) {
        if (topo == elementos.length - 1) return;
        elementos[++topo] = p;
    }

    public Pixel desempilhar() {
        if (estaVazia()) return null;
        return elementos[topo--];
    }
}