package br.com.grocha.musicas.interacoes;

import br.com.grocha.musicas.modelos.Audio;

public class Interacoes {
    public static void curtirVariasVezes(Audio audio, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            audio.curte();
        }
    }

    public static void reproduzirVariasVezes(Audio audio, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            audio.reproduz();
        }
    }
}
