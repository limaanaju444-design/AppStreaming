package conteudos;

import usuarios.Usuario;

public class Playlist {
    private Usuario criador;
    private int qtdMusicas;

    public Playlist(Usuario criador, int qtdMusicas) {
        this.criador = criador;
        this.qtdMusicas = qtdMusicas;
    }

    public void reproduzir() {
        System.out.println("Reproduzindo playlist criada por " + criador.getNome() + " com " + qtdMusicas + " músicas.");
    }
}