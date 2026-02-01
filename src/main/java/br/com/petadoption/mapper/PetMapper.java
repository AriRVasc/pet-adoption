package br.com.petadoption.mapper;


import br.com.petadoption.dto.response.PetResponseDTO;
import br.com.petadoption.entity.Pet;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PetMapper {

    public Pet toEntity(br.com.petadoption.dto.request.PetRequestDTO dto) {
        Pet pet = new Pet();
        pet.nome = dto.nome;
        pet.idade = dto.idade;
        pet.raca = dto.raca;
        return pet;
    }

    public PetResponseDTO toResponse(Pet pet) {
        PetResponseDTO dto = new PetResponseDTO();
        dto.id = pet.id;
        dto.nome = pet.nome;
        dto.idade = pet.idade;
        dto.raca = pet.raca;
        return dto;
    }
}