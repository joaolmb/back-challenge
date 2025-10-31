// src/main/java/br/com/fiap/resource/SaleResource.java
package br.com.fiap.resource;

import br.com.fiap.dao.SaleDao;
import br.com.fiap.dto.CreateSaleDto;
import br.com.fiap.model.Sale;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.time.LocalDate;
import java.util.List;

@Path("sale")
public class SaleResource {

    private SaleDao dao = new SaleDao();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sale> findAll() {
        return dao.findAll();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findById(@PathParam("id") Long id) {
        Sale sale = dao.findById(id);
        if (sale != null) {
            return Response.ok(sale).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response save(CreateSaleDto dto) {
        Sale sale = new Sale();
        sale.setUserId(dto.getUserId());
        sale.setProductId(dto.getProductId());
        sale.setQuantity(dto.getQuantity());
        sale.setSaleDate(LocalDate.now());

        Sale savedSale = dao.save(sale);

        return Response.status(Response.Status.CREATED).entity(savedSale).build();
    }
}