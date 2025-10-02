package usuarios;

public class Artista extends Usuario {
    private String estilo;

    public Artista(int id, String nome, String email, String estilo) {
        super(id, nome, email);
        this.estilo = estilo;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Artista: " + nome + " - " + email + " - Estilo: " + estilo);
    }

    public void publicarConteudo() {
        System.out.println(nome + " publicou uma nova música!");
    }
}