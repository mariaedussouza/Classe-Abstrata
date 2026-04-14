import java.util.Random;

public class TermostatoSmart implements DispositivoLigavel, SensorTemperatura {

    private boolean ligado = false;

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("Termostato ligado 🌡️");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("Termostato desligado");
    }

    @Override
    public double lerTemperatura() {
        if (!ligado) {
            System.out.println("Termostato desligado, não dá pra ler temperatura.");
            return 0;
        }

        Random random = new Random();
        double temperatura = 20 + (10 * random.nextDouble()); // entre 20 e 30

        System.out.println("Temperatura atual: " + temperatura + "°C");
        return temperatura;
    }
}
