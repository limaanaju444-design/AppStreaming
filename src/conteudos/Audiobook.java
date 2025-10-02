package conteudos;

import usuarios.Narrador;

public class Audiobook extends Conteudo {
    private Narrador narrador;
    private int capitulos;

    public Audiobook(int id, String titulo, double duracao, Narrador narrador, int capitulos) {
        super(id, titulo, duracao);
        this.narrador = narrador;
        this.capitulos = capitulos;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Audiobook: " + titulo + " - Capítulos: " + capitulos);
    }

    public void ouvir() {
        System.out.println("Ouvindo audiobook: " + titulo);
    }
}
