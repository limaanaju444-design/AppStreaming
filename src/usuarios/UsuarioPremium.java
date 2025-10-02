package usuarios;

public class UsuarioPremium extends Usuario {
    private double mensalidade;

    public UsuarioPremium(int id, String nome, String email, double mensalidade) {
        super(id, nome, email);
        this.mensalidade = mensalidade;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Usuário Premium: " + nome + " - " + email + " - Mensalidade: " + mensalidade);
    }

    public void baixar(String conteudo) {
        System.out.println(nome + " baixou " + conteudo);
    }
}
