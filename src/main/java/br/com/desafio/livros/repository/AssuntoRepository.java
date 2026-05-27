package br.com.desafio.livros.repository;

import br.com.desafio.livros.model.Assunto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssuntoRepository extends JpaRepository<Assunto, Long> {
}
