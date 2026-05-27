package br.com.desafio.livros.service;

import br.com.desafio.livros.exception.RecursoNaoEncontradoException;
import br.com.desafio.livros.model.Autor;
import br.com.desafio.livros.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository repository;

    public AutorService(AutorRepository repository) {
        this.repository = repository;
    }

    public List<Autor> listar() {
        return repository.findAll();
    }

    public Autor buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor nao encontrado: " + id));
    }

    public Autor salvar(Autor autor) {
        autor.setCodAu(null);
        return repository.save(autor);
    }

    public Autor atualizar(Long id, Autor entrada) {
        Autor autor = buscar(id);
        autor.setNome(entrada.getNome());
        return repository.save(autor);
    }

    public void remover(Long id) {
        repository.delete(buscar(id));
    }
}
