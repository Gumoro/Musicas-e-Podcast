package br.com.grocha.musicas.modelos;

public class Musica extends Audio {
    private String album;
    private String cantor;
    private String generoMusica;


    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getCantor() {
        return cantor;
    }

    public void setCantor(String cantor) {
        this.cantor = cantor;
    }

    public String getGeneroMusica() {
        return generoMusica;
    }

    public void setGeneroMusica(String generoMusica) {
        this.generoMusica = generoMusica;
    }

    @Override
    public int getClassificacao() {
        if (this.getTotalReproducoes()>2000) {
            return 10;
        } else {
            return 7;
        }
    }
}