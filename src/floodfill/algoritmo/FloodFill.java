package floodfill.algoritmo;

import floodfill.model.Pixel;
import floodfill.estruturas.Fila;
import floodfill.estruturas.Pilha;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class FloodFill {

    private BufferedImage imagem;
    private Fila fila;
    private Pilha pilha;
    private Color novaCor = new Color(255, 192, 203);
    private Color corAlvo;

    private static final int PIXELS_POR_FRAME = 10000;

    public FloodFill(BufferedImage imagem) {
        this.imagem = imagem;
    }

    public void executarComFila(int x, int y, boolean[][] visitado, int[] contador, int[] pixelCounter) throws IOException {
        fila = new Fila(imagem.getWidth() * imagem.getHeight());
        fila.enfileirar(new Pixel(x, y));
        corAlvo = new Color(imagem.getRGB(x, y));

        while (!fila.estaVazia()) {
            Pixel atual = fila.desenfileirar();
            int px = atual.x;
            int py = atual.y;

            if (px < 0 || py < 0 || px >= imagem.getWidth() || py >= imagem.getHeight()) continue;
            if (visitado[px][py]) continue;

            Color corPixel = new Color(imagem.getRGB(px, py));
            if (!isCorSimilar(corPixel, corAlvo, 10)) continue;

            imagem.setRGB(px, py, novaCor.getRGB());
            visitado[px][py] = true;

            pixelCounter[0]++;
            if (pixelCounter[0] >= PIXELS_POR_FRAME) {
                salvarFrame(contador);
                pixelCounter[0] = 0;
            }

            fila.enfileirar(new Pixel(px + 1, py));
            fila.enfileirar(new Pixel(px - 1, py));
            fila.enfileirar(new Pixel(px, py + 1));
            fila.enfileirar(new Pixel(px, py - 1));
        }
    }

    public void executarComPilha(int x, int y, boolean[][] visitado, int[] contador, int[] pixelCounter) throws IOException {
        pilha = new Pilha(imagem.getWidth() * imagem.getHeight());
        pilha.empilhar(new Pixel(x, y));
        corAlvo = new Color(imagem.getRGB(x, y));

        while (!pilha.estaVazia()) {
            Pixel atual = pilha.desempilhar();
            int px = atual.x;
            int py = atual.y;

            if (px < 0 || py < 0 || px >= imagem.getWidth() || py >= imagem.getHeight()) continue;
            if (visitado[px][py]) continue;

            Color corPixel = new Color(imagem.getRGB(px, py));
            if (!isCorSimilar(corPixel, corAlvo, 10)) continue;

            imagem.setRGB(px, py, novaCor.getRGB());
            visitado[px][py] = true;

            pixelCounter[0]++;
            if (pixelCounter[0] >= PIXELS_POR_FRAME) {
                salvarFrame(contador);
                pixelCounter[0] = 0;
            }

            pilha.empilhar(new Pixel(px + 1, py));
            pilha.empilhar(new Pixel(px - 1, py));
            pilha.empilhar(new Pixel(px, py + 1));
            pilha.empilhar(new Pixel(px, py - 1));
        }
    }

    public void executarFloodFillCompleto() throws IOException {
        boolean[][] visitado = new boolean[imagem.getWidth()][imagem.getHeight()];
        int[] contador = {0};
        int[] pixelCounter = {0};

        for (int y = 0; y < imagem.getHeight(); y++) {
            for (int x = 0; x < imagem.getWidth(); x++) {
                Color corPixel = new Color(imagem.getRGB(x, y));
                if (!visitado[x][y] && isBranco(corPixel)) {
                    if (contador[0] % 2 == 0) {
                        executarComFila(x, y, visitado, contador, pixelCounter);
                    } else {
                        executarComPilha(x, y, visitado, contador, pixelCounter);
                    }
                }
            }
        }

        salvarFrame(contador);
    }

    private void salvarFrame(int[] contador) throws IOException {
        File arquivoFrame = new File("frame_" + contador[0] + ".png");
        ImageIO.write(imagem, "png", arquivoFrame);
        contador[0]++;
    }

    private boolean isBranco(Color cor) {
        int tolerancia = 10;
        return cor.getRed() > 255 - tolerancia &&
                cor.getGreen() > 255 - tolerancia &&
                cor.getBlue() > 255 - tolerancia;
    }

    private boolean isCorSimilar(Color a, Color b, int tolerancia) {
        return Math.abs(a.getRed() - b.getRed()) <= tolerancia &&
                Math.abs(a.getGreen() - b.getGreen()) <= tolerancia &&
                Math.abs(a.getBlue() - b.getBlue()) <= tolerancia;
    }

    public BufferedImage getImagem() {
        return imagem;
    }
}