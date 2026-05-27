package br.com.desafio.livros.controller;

import br.com.desafio.livros.model.Assunto;
import br.com.desafio.livros.service.AssuntoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/assuntos")
public class AssuntoController {

    private final AssuntoService service;

    public AssuntoController(AssuntoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Assunto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Assunto buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Assunto salvar(@Valid @RequestBody Assunto assunto) {
        return service.salvar(assunto);
    }

    @PutMapping("/{id}")
    public Assunto atualizar(@PathVariable Long id, @Valid @RequestBody Assunto assunto) {
        return service.atualizar(id, assunto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}
