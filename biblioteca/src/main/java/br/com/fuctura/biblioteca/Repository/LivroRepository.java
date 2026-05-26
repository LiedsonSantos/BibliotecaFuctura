package br.com.fuctura.biblioteca.Repository;

import br.com.fuctura.biblioteca.Entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Integer> {

}
