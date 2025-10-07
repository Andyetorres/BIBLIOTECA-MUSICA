package modelo;

public class Canción {

    //titulo, atista y duración

    private String titulo;
    private String artista;
    private Integer duración;

    // constructor

    public Canción (){}

    public Canción (String titulo, String artista, int duración){
        this.titulo=titulo;
        this.artista=artista;
        this.duración=duración;
    }

    // getter y setter

    public String getTitulo (){
        return titulo;
    }

    public void setTitulo (String titulo){
        this.titulo=titulo;
    }

    public String getArtista (){
        return artista;
    }

    public void setArtista (String artista){
        this.artista=artista;
    }

    public Integer getDuración (){
        return duración;
    }

    public void setDuración (Integer duración){
        this.duración=duración;
    }


    // Metodos

    public String mostrarInfo() {
        return titulo + " - " + artista + "(" + duración + ") " + "seg";
    }
}