package br.com.literalura.literalura;

import br.com.literalura.literalura.model.Autor;
import br.com.literalura.literalura.model.Livro;
import br.com.literalura.literalura.repository.AutorRepository;
import br.com.literalura.literalura.repository.LivroRepository;
import br.com.literalura.literalura.service.ApiService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Menu implements CommandLineRunner {

    private final ApiService apiService;
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public Menu(ApiService apiService, LivroRepository livroRepository, AutorRepository autorRepository) {
        this.apiService = apiService;
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nMENU:");
            System.out.println("1 - Buscar livro por título e salvar");
            System.out.println("2 - Listar todos os livros");
            System.out.println("3 - Listar todos os autores");
            System.out.println("4 - Listar autores vivos em determinado ano");
            System.out.println("5 - Quantidade de livros por idioma");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            int opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> buscarLivro(scanner);
                case 2 -> listarLivros();
                case 3 -> listarAutores();
                case 4 -> listarAutoresVivos(scanner);
                case 5 -> contarLivrosPorIdioma(scanner);
                case 0 -> {
                    System.out.println("Programa encerrado.");
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private void buscarLivro(Scanner scanner) throws Exception {
        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine();

        String json = apiService.buscarLivroPorTitulo(titulo);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(json);
        JsonNode firstBook = root.path("results").get(0);

        if (firstBook != null) {
            Livro livro = new Livro();
            livro.setTitulo(firstBook.path("title").asText());
            livro.setIdioma(firstBook.path("languages").get(0).asText());
            livro.setDownloads(firstBook.path("download_count").asInt());

            JsonNode authorNode = firstBook.path("authors").get(0);
            String nomeAutor = authorNode.path("name").asText();
            Integer nascimento = authorNode.path("birth_year").isInt() ? authorNode.path("birth_year").asInt() : null;
            Integer falecimento = authorNode.path("death_year").isInt() ? authorNode.path("death_year").asInt() : null;

            Autor autorExistente = autorRepository.findOrCreate(nomeAutor, nascimento, falecimento);
            livro.setAutor(autorExistente);
            livroRepository.save(livro);

            System.out.println("Livro salvo: " + livro.getTitulo() + " - Autor: " + autorExistente.getNome());
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    private void listarLivros() {
        List<Livro> livros = livroRepository.findAll();
        if (livros.isEmpty()) System.out.println("Nenhum livro cadastrado.");
        else livros.forEach(l -> System.out.println(l.getTitulo() + " - " + l.getAutor().getNome()));
    }

    private void listarAutores() {
        List<Autor> autores = autorRepository.findAll();
        if (autores.isEmpty()) System.out.println("Nenhum autor cadastrado.");
        else autores.forEach(a -> System.out.println(a.getNome() + " (" +
                (a.getAnoNascimento() != null ? a.getAnoNascimento() : "?") + " - " +
                (a.getAnoFalecimento() != null ? a.getAnoFalecimento() : "vivo") + ")"));
    }

    private void listarAutoresVivos(Scanner scanner) {
        System.out.print("Digite o ano: ");
        int ano = Integer.parseInt(scanner.nextLine());
        List<Autor> vivos = autorRepository.findVivosEmAno(ano);
        if (vivos.isEmpty()) System.out.println("Nenhum autor vivo nesse ano.");
        else vivos.forEach(a -> System.out.println(a.getNome()));
    }

    private void contarLivrosPorIdioma(Scanner scanner) {
        System.out.print("Digite o idioma: ");
        String idioma = scanner.nextLine();
        List<Livro> livros = livroRepository.findByIdioma(idioma);
        System.out.println("Quantidade de livros em " + idioma + ": " + livros.size());
    }
}