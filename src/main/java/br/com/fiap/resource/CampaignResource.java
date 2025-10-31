// src/main/java/br/com/fiap/resource/CampaignResource.java
package br.com.fiap.resource;

import br.com.fiap.dao.CampaignDao;
import br.com.fiap.dto.CreateCampaignDto;
import br.com.fiap.model.Campaign;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.time.LocalDate;
import java.util.List;

@Path("campaign")
public class CampaignResource {

    private CampaignDao dao = new CampaignDao();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Campaign> findAll() {
        return dao.findAll();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findById(@PathParam("id") Long id) {
        Campaign campaign = dao.findById(id);
        if (campaign != null) {
            return Response.ok(campaign).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response save(CreateCampaignDto dto) {
        Campaign campaign = new Campaign();
        campaign.setName(dto.getName());
        campaign.setDescription(dto.getDescription());
        campaign.setStartDate(LocalDate.parse(dto.getStartDate())); // Conversão simples
        campaign.setEndDate(LocalDate.parse(dto.getEndDate()));     // Conversão simples

        Campaign savedCampaign = dao.save(campaign);

        // Retorna o objeto criado, seguindo o padrão do UserResource 
        return Response.status(Response.Status.CREATED).entity(savedCampaign).build();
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