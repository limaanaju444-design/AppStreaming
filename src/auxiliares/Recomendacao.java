package auxiliares;

public class Recomendacao {
    private String mensagem;

    public Recomendacao(String mensagem) {
        this.mensagem = mensagem;
    }

    public void sugerir() {
        System.out.println("Recomendação: " + mensagem);
    }
}
