public class FechaduraEletronica implements Autenticavel, DispositivoLigavel {
    private boolean ligada  = false;
    private final String senhacorreta = "3456";

    @Override
    public void validarAcesso(String senha) {
        if (senha.equals(senhaCorreta)) {
            System.out.println("Acesso permitido!");
            ligar();
        } else {
            System.out.println("Acesso negado!");
        }
    }

    @Override
    public void ligar() {
        ligada = true;
        System.out.println("Fechadura destrancada 🔓");
    }

    @Override
    public void desligar() {
        ligada = false;
        System.out.println("Fechadura trancada 🔒");
    }
}

