package floodfill.estruturas;

import floodfill.model.Pixel;

public class Fila {
    private Pixel[] elementos;
    private int tamanho;

    public Fila(int capacidade) {
        elementos = new Pixel[capacidade];
        tamanho = 0;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public void enfileirar(Pixel p) {
        if (tamanho == elementos.length) return;
        elementos[tamanho++] = p;
    }

    public Pixel desenfileirar() {
        if (estaVazia()) return null;
        Pixel primeiro = elementos[0];
        for (int i = 0; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        tamanho--;
        return primeiro;
    }
}