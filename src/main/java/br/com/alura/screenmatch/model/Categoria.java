package br.com.alura.screenmatch.model;

public enum Categoria {
    ACAO("Action", "Ação"),
    ROMANCE("Romance", "Romance"),
    COMEDIA("Comedy", "Comédia"),
    DRAMA("Drama", "Drama"),
    CRIME("Crime", "Crime"),
    ANIMACAO("Animation", "Animação"),
    FANTASIA("Fantasy", "Fantasia"),
    AVENTURA("Adventure", "Aventura"),
    TERROR("Horror", "Terror"),
    MISTERIO("Mystery", "Mistério"),
    DOCUMENTARIO("Documentary", "Documentário"),
    BIOGRAFIA("Biography", "Biografia"),
    FAMILIA("Family", "Família"),
    MUSICAL("Musical", "Musical"),
    GUERRA("War", "Guerra"),
    FICCAO_CIENTIFICA("Sci-Fi", "Ficção Científica"),
    FAROESTE("Western", "Faroeste"),
    HISTORICO("History", "Histórico"),
    THRILLER("Thriller", "Suspense"),
    ESPORTE("Sport", "Esporte");

    private String categoriaOmdb;
    private String categoriaPortugues;

    Categoria(String categoriaOmdb, String categoriaPortugues) {
        this.categoriaOmdb = categoriaOmdb;
        this.categoriaPortugues = categoriaPortugues;
    }

    public static Categoria fromString(String text) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.categoriaOmdb.equalsIgnoreCase(text)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Nenhuma categoria encontrada para a string fornecida: " + text);
    }

    public static Categoria fromPortugues(String text) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.categoriaPortugues.equalsIgnoreCase(text)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Nenhuma categoria encontrada para a string fornecida: " + text);
    }
}


