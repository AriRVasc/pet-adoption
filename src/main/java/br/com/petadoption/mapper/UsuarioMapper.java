package br.com.petadoption.mapper;

import br.com.petadoption.dto.request.UsuarioRequestDTO;
import br.com.petadoption.dto.response.UsuarioResponseDTO;
import br.com.petadoption.entity.Usuario;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UsuarioMapper {

    public Usuario toEntity(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.nome = dto.nome;
        usuario.email = dto.email;
        usuario.telefone = dto.telefone;
        return usuario;
    }

    public UsuarioResponseDTO toResponse(Usuario usuario) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.id = usuario.id;
        dto.nome = usuario.nome;
        dto.email = usuario.email;
        dto.telefone = usuario.telefone;
        return dto;
    }
}
