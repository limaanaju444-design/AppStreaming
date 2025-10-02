package conteudos;

import java.util.ArrayList;

public class Album {
    private String nome;
    private int ano;
    private ArrayList<String> musicas = new ArrayList<>();

    public Album(String nome, int ano) {
        this.nome = nome;
        this.ano = ano;
    }

    public void addMusica(String musica) {
        musicas.add(musica);
        System.out.println("Música adicionada: " + musica);
    }

    public void exibirInfo() {
        System.out.println("Álbum: " + nome + " (" + ano + ")");
        System.out.println("Músicas: " + musicas);
    }
}
