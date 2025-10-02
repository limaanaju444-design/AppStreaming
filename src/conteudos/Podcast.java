package conteudos;

import usuarios.Apresentador;

public class Podcast extends Conteudo {
    private Apresentador apresentador;
    private int episodios;

    public Podcast(int id, String titulo, double duracao, Apresentador apresentador, int episodios) {
        super(id, titulo, duracao);
        this.apresentador = apresentador;
        this.episodios = episodios;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Podcast: " + titulo + " - Episódios: " + episodios);
    }

    public void ouvir() {
        System.out.println("Ouvindo podcast: " + titulo);
    }
}
