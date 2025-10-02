package auxiliares;

public class Historico {
    private String descricao;

    public Historico(String descricao) {
        this.descricao = descricao;
    }

    public void exibir() {
        System.out.println("Histórico: " + descricao);
    }
}
