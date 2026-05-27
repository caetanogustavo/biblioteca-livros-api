package br.com.desafio.livros.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class RelatorioServiceTest {

    @Autowired
    private RelatorioService relatorioService;

    @Test
    void deveGerarPdfDeLivrosPorAutor() {
        byte[] pdf = relatorioService.gerarLivrosPorAutor();

        assertThat(pdf).isNotEmpty();
        assertThat(new String(pdf, 0, 4)).isEqualTo("%PDF");
    }
}
