package br.com.literalura.literalura.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import br.com.literalura.literalura.model.Livro;
import br.com.literalura.literalura.model.Autor;

public class JsonParser {
    private final ObjectMapper mapper = new ObjectMapper();

    public Livro parseLivro(String json) throws Exception {
        JsonNode root = mapper.readTree(json);
        JsonNode firstBook = root.path("results").get(0); // pegar o primeiro livro
        if (firstBook == null) return null;

        Livro livro = new Livro();
        livro.setTitulo(firstBook.path("title").asText());
        livro.setIdioma(firstBook.path("languages").get(0).asText());
        livro.setDownloads(firstBook.path("download_count").asInt());

        JsonNode authorNode = firstBook.path("authors").get(0); // pegar o primeiro autor
        Autor autor = new Autor();
        autor.setNome(authorNode.path("name").asText());
        autor.setAnoNascimento(authorNode.path("birth_year").isInt() ? authorNode.path("birth_year").asInt() : null);
        autor.setAnoFalecimento(authorNode.path("death_year").isInt() ? authorNode.path("death_year").asInt() : null);

        livro.setAutor(autor);
        return livro;
    }
}