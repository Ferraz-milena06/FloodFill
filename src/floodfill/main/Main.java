package floodfill.main;

import floodfill.algoritmo.FloodFill;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        try {
            File arquivoEntrada = new File("coracao.png");
            BufferedImage imagem = ImageIO.read(arquivoEntrada);

            FloodFill floodFill = new FloodFill(imagem);


            floodFill.executarFloodFillCompleto();

            File arquivoSaida = new File("saida.png");
            ImageIO.write(floodFill.getImagem(), "png", arquivoSaida);

            System.out.println("Processo finalizado!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}