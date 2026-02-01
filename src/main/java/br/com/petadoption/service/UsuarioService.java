package br.com.petadoption.service;

import br.com.petadoption.entity.Usuario;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class UsuarioService {

    public List<Usuario> findAll(){
        return Usuario.findAll().list();

    }

    public Usuario findById(Long id){
        Usuario usuario = Usuario.findById(id);
        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        return usuario;
    }

    public Usuario cadastrar(Usuario usuario){
        usuario.persist();
        return usuario;
    }

    public void remover(Long id){
        Usuario usuario = Usuario.findById(id);
        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        usuario.delete();
    }
}
