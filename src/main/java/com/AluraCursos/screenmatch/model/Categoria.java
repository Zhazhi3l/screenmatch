package com.AluraCursos.screenmatch.model;

public enum Categoria {
    ACCION("Action", "Acción"),
    ROMANCE("Romance", "Romance"),
    COMEDIA("Comedy", "Comedia"),
    DRAMA("Drama", "Drama"),
    CRIMEN("Crime", "Crimen");

    private String categoriaOMD;
    private String categoriaEspanol;

    Categoria (String categoriaOMD, String categoriaEspanol){
        this.categoriaOMD = categoriaOMD;
        this.categoriaEspanol = categoriaEspanol;
    }

    public static Categoria fromString(String texto){
        for (Categoria categoria : Categoria.values()){
            if (categoria.categoriaOMD.equalsIgnoreCase(texto)){
                return categoria;
            }
        }
        throw new IllegalArgumentException("Categoria desconocida: " + texto);
    }

    public static Categoria fromEspanol(String texto){
        for (Categoria categoria : Categoria.values()){
            if (categoria.categoriaEspanol.equalsIgnoreCase(texto)){
                return categoria;
            }
        }
        throw new IllegalArgumentException("Ninguna categoria encontrada de: " + texto);
    }

}
