package br.com.desafio.livros.service;

import br.com.desafio.livros.dto.LivroRequest;
import br.com.desafio.livros.model.Assunto;
import br.com.desafio.livros.model.Autor;
import br.com.desafio.livros.model.Livro;
import br.com.desafio.livros.repository.AssuntoRepository;
import br.com.desafio.livros.repository.AutorRepository;
import br.com.desafio.livros.repository.LivroRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class LivroServiceTest {

    @Autowired
    private LivroService livroService;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private AssuntoRepository assuntoRepository;

    @Test
    void deveCadastrarLivroComAutorAssuntoEValor() {
        Autor autor = new Autor();
        autor.setNome("Autor Teste");
        autor = autorRepository.save(autor);

        Assunto assunto = new Assunto();
        assunto.setDescricao("Assunto Teste");
        assunto = assuntoRepository.save(assunto);

        LivroRequest request = new LivroRequest();
        request.setTitulo("Livro de Teste");
        request.setEditora("Editora Teste");
        request.setEdicao(1);
        request.setAnoPublicacao("2026");
        request.setValor(new BigDecimal("99.90"));
        request.setAutoresIds(Collections.singleton(autor.getCodAu()));
        request.setAssuntosIds(Collections.singleton(assunto.getCodAs()));

        Livro salvo = livroService.salvar(request);

        Livro encontrado = livroRepository.findById(salvo.getCodl()).orElse(null);
        assertThat(encontrado).isNotNull();
        assertThat(encontrado.getValor()).isEqualByComparingTo("99.90");
        assertThat(encontrado.getAutores()).hasSize(1);
        assertThat(encontrado.getAssuntos()).hasSize(1);
    }
}
