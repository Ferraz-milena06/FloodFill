package floodfill.estruturas;

import floodfill.model.Pixel;

public class Fila {
    private Pixel[] elementos;
    private int inicio;  // Índice do primeiro elemento
    private int fim;     // Índice onde inserir o próximo
    private int tamanho;
    private int capacidade;

    public Fila(int capacidade) {
        this.capacidade = capacidade;
        elementos = new Pixel[capacidade];
        inicio = 0;
        fim = 0;
        tamanho = 0;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public boolean estaCheia() {
        return tamanho == capacidade;
    }

    public void enfileirar(Pixel p) {
        if (estaCheia()) return;
        elementos[fim] = p;
        fim = (fim + 1) % capacidade;  // Volta ao início se necessário
        tamanho++;
    }

    public Pixel desenfileirar() {
        if (estaVazia()) return null;
        Pixel primeiro = elementos[inicio];
        inicio = (inicio + 1) % capacidade;  // Avança o início circularmente
        tamanho--;
        return primeiro;
    }
}
