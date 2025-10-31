// src/main/java/br/com/fiap/resource/ConnectionResource.java
package br.com.fiap.resource;

import br.com.fiap.dao.ConnectionDao;
import br.com.fiap.dto.CreateConnectionDto;
import br.com.fiap.model.Connection;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.time.LocalDate;
import java.util.List;

@Path("connection")
public class ConnectionResource {

    private ConnectionDao dao = new ConnectionDao();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Connection> findAll() {
        return dao.findAll();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response save(CreateConnectionDto dto) {
        Connection connection = new Connection();
        connection.setUserIdFrom(dto.getUserIdFrom());
        connection.setUserIdTo(dto.getUserIdTo());
        connection.setConnectionDate(LocalDate.now());

        Connection savedConnection = dao.save(connection);

        return Response.status(Response.Status.CREATED).entity(savedConnection).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        if (dao.delete(id)) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}