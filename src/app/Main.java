package app;

import usuarios.*;
import conteudos.*;
import auxiliares.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando aplicativo de streaming de áudio");

        // Usuários
        UsuarioGratuito usuarioGratuito = new UsuarioGratuito(1, "Ana", "ana@email.com", true);
        UsuarioPremium usuarioPremium = new UsuarioPremium(2, "Nichollas", "nichollas@email.com", 19.90);
        UsuarioFamilia usuarioFamilia = new UsuarioFamilia(3, "Família Tomaz Santos", "familia@email.com", 4);

        Artista artista = new Artista(4, "Gabriela Rocha", "gabirocha@email.com", "Gospel");
        Narrador narrador = new Narrador(5, "Nelson Rodrigues", "nelson@email.com", "Dramático");
        Apresentador apresentador = new Apresentador(6, "Eliana", "eliana@email.com", "Eliana");

        // Exibindo informações
        System.out.println("\n--- Informações dos Usuários ---");
        usuarioGratuito.exibirInfo();
        usuarioPremium.exibirInfo();
        usuarioFamilia.exibirInfo();
        artista.exibirInfo();
        narrador.exibirInfo();
        apresentador.exibirInfo();

        // Álbuns
        Album album1 = new Album("Mais Tocadas", 2022);
        Album album2 = new Album("Lançamentos", 2023);

        Musica musica = new Musica(1, "Me atraiu", 4.5, artista, album1);
        Podcast podcast = new Podcast(2, "JesusCopy", 45.0, apresentador, 10);
        Audiobook audiobook = new Audiobook(3, "Além das Desculpas", 360.0, narrador, 12);

        album2.addMusica("Lançamento 1");
        album2.addMusica("Lançamento 2");

        System.out.println("\n--- Manipulação de Conteúdos ---");
        musica.tocar();
        podcast.ouvir();
        audiobook.ouvir();

        System.out.println("\n--- Playlists e Histórico ---");
        Playlist playlist = new Playlist(apresentador, 5);
        playlist.reproduzir();

        Historico historico = new Historico("Músicas ouvidas recentemente");
        historico.exibir();

        album1.addMusica("Sinto Fluir");
        album1.addMusica("Minha escolha diária");

        System.out.println("\n--- Informações dos Álbuns ---");
        album1.exibirInfo();
        album2.exibirInfo();

        System.out.println("\n--- Pagamentos e Assinaturas ---");
        Pagamento pagamento = new Pagamento("Cartão de Crédito", 19.90);
        pagamento.processar();

        Assinatura assinatura = new Assinatura();
        assinatura.setTipo("Premium");
        assinatura.setPreco(19.90);
        assinatura.exibir();

        System.out.println("\n--- Avaliações e Comentários ---");
        Avaliacao avaliacao = new Avaliacao("Ótima música!", 5);
        avaliacao.avaliar();

        Comentario comentario = new Comentario("Adorei esse podcast!", usuarioPremium);
        System.out.println("Comentário de " + comentario.getUsuario().getNome() + ": " + comentario.getTexto());

        Genero genero = new Genero("Pop");
        System.out.println("Gênero criado: " + genero.getNome());

        Recomendacao recomendacao = new Recomendacao("Baseado nos seus gostos musicais");
        recomendacao.sugerir();

        System.out.println("\n--- Funcionalidades Específicas ---");
        usuarioPremium.baixar("Música: Minha morada");
        usuarioGratuito.ouvirAnuncio();
        usuarioFamilia.adicionarMembro();
        artista.publicarConteudo();
        narrador.narrar();
        apresentador.apresentar();

        System.out.println("\nAplicativo encerrado com sucesso!");
    }
}
