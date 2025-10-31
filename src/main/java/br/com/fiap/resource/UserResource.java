package br.com.fiap.resource;

import br.com.fiap.dao.UserDao;
import br.com.fiap.exception.EntidadeNaoEncontradaException;
import br.com.fiap.model.User;
import br.com.fiap.dto.CreateUserDto;
import br.com.fiap.dto.UserDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import org.modelmapper.ModelMapper;

import java.net.URI;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

@Path("users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {
    private UserDao userDao;

    public UserResource() throws SQLException {
        this.userDao = new UserDao();
    }

    @GET
    public List<UserDto> listar() throws SQLException {
        ModelMapper mapper = new ModelMapper();
        return userDao.listar().stream().map(u -> mapper.map(u, UserDto.class)).collect(Collectors.toList());
    }

    @GET
    @Path("{id}")
    public Response buscarPorId(@PathParam("id") Long id) throws SQLException {
        try {
            User user = userDao.pesquisar(id);
            ModelMapper mapper = new ModelMapper();
            return Response.ok(mapper.map(user, UserDto.class)).build();
        } catch (EntidadeNaoEncontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @POST
    public Response cadastrar(CreateUserDto dto, @Context UriInfo uriInfo) throws SQLException {
        ModelMapper mapper = new ModelMapper();
        User u = mapper.map(dto, User.class);
        userDao.cadastrar(u);
        URI uri = uriInfo.getAbsolutePathBuilder().path(String.valueOf(u.getId())).build();
        return Response.created(uri).entity(mapper.map(u, UserDto.class)).build();
    }

    @PUT
    @Path("{id}")
    public Response atualizar(@PathParam("id") Long id, CreateUserDto dto) throws SQLException {
        try {
            ModelMapper mapper = new ModelMapper();
            User u = mapper.map(dto, User.class);
            u.setId(id);
            userDao.atualizar(u);
            return Response.ok(mapper.map(u, UserDto.class)).build();
        } catch (EntidadeNaoEncontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @DELETE
    @Path("{id}")
    public Response remover(@PathParam("id") Long id) throws SQLException {
        try {
            userDao.remover(id);
            return Response.noContent().build();
        } catch (EntidadeNaoEncontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    // extra: find by email
    @GET
    @Path("search")
    public Response findByEmail(@QueryParam("email") String email) throws SQLException {
        User u = userDao.findByEmail(email);
        if (u == null) return Response.status(Response.Status.NOT_FOUND).build();
        ModelMapper mapper = new ModelMapper();
        return Response.ok(mapper.map(u, UserDto.class)).build();
    }
}
