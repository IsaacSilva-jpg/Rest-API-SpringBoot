package com.example.demo; // ¡Ojo! Esta línea es obligatoria

public class Tarea {
    private int id;
    private String titulo;
    private boolean completada;

    // Constructor vacío
    public Tarea() {} 

    public Tarea(int id, String titulo, boolean completada) {
        this.id = id;
        this.titulo = titulo;
        this.completada = completada;
    }

    // Getters
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public boolean isCompletada() { return completada; }
}
