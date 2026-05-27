package br.com.desafio.livros.controller;

import br.com.desafio.livros.service.RelatorioService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/relatorios")
public class RelatorioController {

    private final RelatorioService service;

    public RelatorioController(RelatorioService service) {
        this.service = service;
    }

    @GetMapping("/livros-por-autor")
    public ResponseEntity<byte[]> livrosPorAutor() {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=livros-por-autor.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(service.gerarLivrosPorAutor());
    }
}
