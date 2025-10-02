package usuarios;

public class Narrador extends Usuario {
    private String estilo;

    public Narrador(int id, String nome, String email, String estilo) {
        super(id, nome, email);
        this.estilo = estilo;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Narrador: " + nome + " - " + email + " - Estilo: " + estilo);
    }

    public void narrar() {
        System.out.println(nome + " está narrando um audiobook.");
    }
}
