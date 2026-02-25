# Literalura – Gerenciador de Livros

## Descrição
**Literalura** é um sistema de gerenciamento de livros em Java usando Spring Boot, que permite:

- Buscar livros por título na API [Gutendex].
- Listar todos os livros cadastrados.
- Listar autores cadastrados.
- Listar autores vivos em um determinado ano.
- Exibir a quantidade de livros por idioma.

O sistema armazena livros e autores em um banco de dados local e permite cadastro manual de livros não encontrados na API.

## Funcionalidades

1. **Buscar livro por título**
   - Integração com a API Gutendex.
   - Salva livros e autores no banco de dados.

2. **Listar todos os livros**
   - Mostra título, idioma, número de downloads e autor.

3. **Listar todos os autores**
   - Mostra nome e anos de nascimento e falecimento.

4. **Listar autores vivos em determinado ano**
   - Filtra autores pelo ano informado.

5. **Quantidade de livros por idioma**
   - Exibe quantos livros existem para cada idioma no banco.

6. **Cadastro manual de livros**
   - Para livros que não estão na API Gutendex.

## Tecnologias Utilizadas

- Java 17+
- Spring Boot 3
- Spring Data JPA
- Postgres
- API Gutendex
- Maven
- Jackson (JSON parsing)

## Pré-requisitos

- Java 17 ou superior
- Maven 3.8+
- Conexão com internet (para buscar livros na API)
- IDE (IntelliJ, Eclipse ou VS Code)

## Estrutura do projeto
src/main/java
├─ br.com.literalura.literalura
│  ├─ Menu.java
│  └─ LiteraluraApplication.java
├─ service
│  ├─ ApiService.java
│  └─ JsonParser.java
├─ repository
│  ├─ AutorRepository.java
│  └─ LivroRepository.java
└─ model
   ├─ Autor.java
   └─ Livro.java

