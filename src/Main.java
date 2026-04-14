public class Main {
    public static void main(String[] args) {

        FechaduraEletronica fechadura = new FechaduraEletronica();
        fechadura.validarAcesso("1234"); // correta
        fechadura.desligar();

        System.out.println("------------------");

        TermostatoSmart termostato = new TermostatoSmart();
        termostato.ligar();
        termostato.lerTemperatura();
        termostato.desligar();
    }
}