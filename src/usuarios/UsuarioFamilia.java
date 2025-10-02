package usuarios;

public class UsuarioFamilia extends Usuario {
    private int qtdMembros;

    public UsuarioFamilia(int id, String nome, String email, int qtdMembros) {
        super(id, nome, email);
        this.qtdMembros = qtdMembros;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Usuário Família: " + nome + " - " + email + " - Membros: " + qtdMembros);
    }

    public void adicionarMembro() {
        qtdMembros++;
        System.out.println("Novo membro adicionado! Total: " + qtdMembros);
    }
}