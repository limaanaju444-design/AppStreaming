package usuarios;

public class UsuarioGratuito extends Usuario {
    private boolean anuncios;

    public UsuarioGratuito(int id, String nome, String email, boolean anuncios) {
        super(id, nome, email);
        this.anuncios = anuncios;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Usuário Gratuito: " + nome + " - " + email);
    }

    public void ouvirAnuncio() {
        System.out.println(nome + " está ouvindo um anúncio.");
    }
}