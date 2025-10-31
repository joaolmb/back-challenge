package br.com.fiap.resource;

import br.com.fiap.dao.ProductDao;
import br.com.fiap.exception.EntidadeNaoEncontradaException;
import br.com.fiap.model.Product;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import org.modelmapper.ModelMapper;

import java.net.URI;
import java.sql.SQLException;
import java.util.List;

@Path("products")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ProductResource {
    private ProductDao productDao;

    public ProductResource() throws SQLException { productDao = new ProductDao(); }

    @GET
    public List<Product> listar() throws SQLException { return productDao.listar(); }

    @GET
    @Path("{id}")
    public Response buscar(@PathParam("id") Long id) throws SQLException {
        try {
            Product p = productDao.pesquisar(id);
            return Response.ok(p).build();
        } catch (EntidadeNaoEncontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @POST
    public Response cadastrar(Product product, @Context UriInfo uriInfo) throws SQLException {
        productDao.cadastrar(product);
        URI uri = uriInfo.getAbsolutePathBuilder().path(String.valueOf(product.getId())).build();
        return Response.created(uri).entity(product).build();
    }

    @PUT
    @Path("{id}")
    public Response atualizar(@PathParam("id") Long id, Product product) throws SQLException {
        product.setId(id);
        try {
            productDao.atualizar(product);
            return Response.ok(product).build();
        } catch (EntidadeNaoEncontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @DELETE
    @Path("{id}")
    public Response remover(@PathParam("id") Long id) throws SQLException {
        try {
            productDao.remover(id);
            return Response.noContent().build();
        } catch (EntidadeNaoEncontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @GET
    @Path("search")
    public List<Product> buscarPorNome(@QueryParam("name") String nome) throws SQLException {
        return productDao.pesquisarPorNome(nome);
    }
}
