package br.com.literalura.literalura.repository;

import br.com.literalura.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
    Autor findByNome(String nome);

    default Autor findOrCreate(String nome, Integer nascimento, Integer falecimento) {
        Autor autor = findByNome(nome);
        if (autor == null) {
            autor = new Autor();
            autor.setNome(nome);
            autor.setAnoNascimento(nascimento);
            autor.setAnoFalecimento(falecimento);
            autor = save(autor);
        }
        return autor;
    }

    default List<Autor> findVivosEmAno(int ano) {
        return findAll().stream()
                .filter(a -> a.getAnoFalecimento() == null || a.getAnoFalecimento() >= ano)
                .toList();
    }
}