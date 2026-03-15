package model;

public class Task{

    private final int id;
    private String titulo;
    private boolean concluido;

    public Task (int id, String titulo){

        this.id = id;
        this.titulo = titulo;
        this.concluido = false;
    }

    public int getId() {

        return id;
    }

    public String getTitulo() {

        return titulo;
    }

    public boolean isConcluido() {

        return concluido;
    }

    public void setConcluido(boolean concluido) {
        this.concluido = concluido;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override

    public String toString (){
        String status = concluido ? "[X]" : "[ ]";
        return status + " " + id + " " + titulo;
    }
}
