package br.com.desafio.livros.service;

import br.com.desafio.livros.dto.LivroRequest;
import br.com.desafio.livros.exception.RecursoNaoEncontradoException;
import br.com.desafio.livros.model.Assunto;
import br.com.desafio.livros.model.Autor;
import br.com.desafio.livros.model.Livro;
import br.com.desafio.livros.repository.AssuntoRepository;
import br.com.desafio.livros.repository.AutorRepository;
import br.com.desafio.livros.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final AssuntoRepository assuntoRepository;

    public LivroService(LivroRepository livroRepository, AutorRepository autorRepository, AssuntoRepository assuntoRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.assuntoRepository = assuntoRepository;
    }

    public List<Livro> listar() {
        return livroRepository.findAll();
    }

    public Livro buscar(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro nao encontrado: " + id));
    }

    public Livro salvar(LivroRequest request) {
        Livro livro = new Livro();
        preencher(livro, request);
        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, LivroRequest request) {
        Livro livro = buscar(id);
        preencher(livro, request);
        return livroRepository.save(livro);
    }

    public void remover(Long id) {
        livroRepository.delete(buscar(id));
    }

    private void preencher(Livro livro, LivroRequest request) {
        livro.setTitulo(request.getTitulo());
        livro.setEditora(request.getEditora());
        livro.setEdicao(request.getEdicao());
        livro.setAnoPublicacao(request.getAnoPublicacao());
        livro.setValor(request.getValor());
        livro.setAutores(buscarAutores(request.getAutoresIds()));
        livro.setAssuntos(buscarAssuntos(request.getAssuntosIds()));
    }

    private Set<Autor> buscarAutores(Set<Long> ids) {
        Set<Autor> autores = new HashSet<>();
        for (Long id : ids) {
            autores.add(autorRepository.findById(id)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Autor nao encontrado: " + id)));
        }
        return autores;
    }

    private Set<Assunto> buscarAssuntos(Set<Long> ids) {
        Set<Assunto> assuntos = new HashSet<>();
        for (Long id : ids) {
            assuntos.add(assuntoRepository.findById(id)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Assunto nao encontrado: " + id)));
        }
        return assuntos;
    }
}
