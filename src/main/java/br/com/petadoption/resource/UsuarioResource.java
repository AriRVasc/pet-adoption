package br.com.petadoption.resource;

import br.com.petadoption.entity.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@ApplicationScoped
@Path("/usuario")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UsuarioResource {

    @GET
    public List<Usuario>  findAll(){
        return Usuario.findAll().list();

    }

    @Transactional
    @POST
    public Usuario cadastrar() { 
        Usuario usuario = new Usuario();
        usuario.nome = "Ana";
        usuario.email = "ana@email.com";
        usuario.telefone = "123456";
        usuario.persist();
        return usuario;
    }

}
