package br.com.grocha.musicas.modelos;

public class Podcast extends Audio {
    private String apresentador;
    private String descricao;
    private String generoPodcast;

    public String getApresentador() {
        return apresentador;
    }

    public void setApresentador(String apresentador) {
        this.apresentador = apresentador;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getGeneroPodcast() {
        return generoPodcast;
    }

    public void setGeneroPodcast(String generoPodcast) {
        this.generoPodcast = generoPodcast;
    }

    @Override
    public int getClassificacao() {
        if (this.getTotalCurtidas()>500){
            return 10;

        } else {
            return 8;
        }

    }
}
