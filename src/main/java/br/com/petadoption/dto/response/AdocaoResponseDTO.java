package br.com.petadoption.dto.response;

import br.com.petadoption.enums.StatusAdocao;

import java.time.LocalDateTime;

public class AdocaoResponseDTO {

    public Long id;

    public Long usuarioId;
    public String usuarioNome;

    public Long petId;
    public String petNome;

    public StatusAdocao status;
    public LocalDateTime dataAdocao;
}
