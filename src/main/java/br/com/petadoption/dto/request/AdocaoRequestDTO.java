package br.com.petadoption.dto.request;

import jakarta.validation.constraints.NotNull;

public class AdocaoRequestDTO {

    @NotNull
    public Long usuarioId;

    @NotNull
    public Long petId;
}
