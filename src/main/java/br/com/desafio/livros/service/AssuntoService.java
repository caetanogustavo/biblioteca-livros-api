package br.com.desafio.livros.service;

import br.com.desafio.livros.exception.RecursoNaoEncontradoException;
import br.com.desafio.livros.model.Assunto;
import br.com.desafio.livros.repository.AssuntoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssuntoService {

    private final AssuntoRepository repository;

    public AssuntoService(AssuntoRepository repository) {
        this.repository = repository;
    }

    public List<Assunto> listar() {
        return repository.findAll();
    }

    public Assunto buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Assunto nao encontrado: " + id));
    }

    public Assunto salvar(Assunto assunto) {
        assunto.setCodAs(null);
        return repository.save(assunto);
    }

    public Assunto atualizar(Long id, Assunto entrada) {
        Assunto assunto = buscar(id);
        assunto.setDescricao(entrada.getDescricao());
        return repository.save(assunto);
    }

    public void remover(Long id) {
        repository.delete(buscar(id));
    }
}
