package br.com.desafio.livros.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ErroApi {

    private LocalDateTime dataHora;
    private int status;
    private String mensagem;
    private List<String> detalhes;

    public ErroApi(LocalDateTime dataHora, int status, String mensagem, List<String> detalhes) {
        this.dataHora = dataHora;
        this.status = status;
        this.mensagem = mensagem;
        this.detalhes = detalhes;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public int getStatus() {
        return status;
    }

    public String getMensagem() {
        return mensagem;
    }

    public List<String> getDetalhes() {
        return detalhes;
    }
}
