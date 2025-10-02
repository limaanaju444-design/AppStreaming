package conteudos;

import usuarios.Artista;

public class Musica extends Conteudo {
    private Artista artista;
    private Album album;

    public Musica(int id, String titulo, double duracao, Artista artista, Album album) {
        super(id, titulo, duracao);
        this.artista = artista;
        this.album = album;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Música: " + titulo + " (" + duracao + " min) - " + artista.getNome());
    }

    public void tocar() {
        System.out.println("Tocando música: " + titulo);
    }
}