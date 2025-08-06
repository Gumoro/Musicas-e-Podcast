package br.com.grocha.musicas.principal;

import br.com.grocha.musicas.interacoes.Interacoes;
import br.com.grocha.musicas.modelos.MinhasPreferidas;
import br.com.grocha.musicas.modelos.Musica;
import br.com.grocha.musicas.modelos.Podcast;

public class Principal {
    public static void main(String[] args) {
        Musica minhaMusica = new Musica();
        minhaMusica.setTitulo("Crazy Train");
        minhaMusica.setCantor("Ozzy");
        minhaMusica.setGeneroMusica("Rock");

        Interacoes.curtirVariasVezes(minhaMusica, 50);
        Interacoes.reproduzirVariasVezes(minhaMusica, 1000);

        System.out.println("=== MÚSICA ===");
        System.out.println("Título: " + minhaMusica.getTitulo());
        System.out.println("Gênero Musical: " + minhaMusica.getGeneroMusica() );
        System.out.println("Total de reproduções: "+ minhaMusica.getTotalReproducoes());
        System.out.println("Total de curtidas: " +minhaMusica.getTotalCurtidas());

        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(minhaMusica);


        Podcast meuPodcast = new Podcast();
        meuPodcast.setTitulo("GuadalupeCast");
        meuPodcast.setApresentador("Gumoro");
        meuPodcast.setGeneroPodcast("Cultura Underground");

        Interacoes.curtirVariasVezes(meuPodcast, 1000);
        Interacoes.reproduzirVariasVezes(meuPodcast, 5000);

        System.out.println();
        System.out.println("=== PODCAST ===");
        System.out.println("Título: " + meuPodcast.getTitulo());
        System.out.println("Gênero: "+ meuPodcast.getGeneroPodcast());
        System.out.println("Total de reproduções: "+ meuPodcast.getTotalReproducoes());
        System.out.println("Total de curtidas: " + meuPodcast.getTotalCurtidas());

        preferidas.inclui(meuPodcast);
    }


}
