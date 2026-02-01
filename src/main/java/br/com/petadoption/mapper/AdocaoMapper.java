package br.com.petadoption.mapper;

import br.com.petadoption.dto.response.AdocaoResponseDTO;
import br.com.petadoption.entity.Adocao;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AdocaoMapper {

    public AdocaoResponseDTO toResponse(Adocao adocao) {
        AdocaoResponseDTO dto = new AdocaoResponseDTO();

        dto.id = adocao.id;

        dto.usuarioId = adocao.usuario.id;
        dto.usuarioNome = adocao.usuario.nome;

        dto.petId = adocao.pet.id;
        dto.petNome = adocao.pet.nome;

        dto.status = adocao.status;
        dto.dataAdocao = adocao.dataAdocao;

        return dto;
    }
}
