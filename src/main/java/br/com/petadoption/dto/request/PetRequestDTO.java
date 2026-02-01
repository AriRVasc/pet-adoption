package br.com.petadoption.dto.request;

import jakarta.validation.constraints.NotBlank;

public class PetRequestDTO {

    @NotBlank
    public String nome;

    @NotBlank
    public String idade;

    @NotBlank
    public String raca;
}
