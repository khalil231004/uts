package org.acme;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Path("/bahasa")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BahasaResource {

    @GET
    public List<Bahasa> getAll() {
        return Bahasa.listAll();
    }

    @POST
    @Transactional
    public void add(Bahasa bahasa) {
        bahasa.persist();
    }

    @PUT
    @Path("/{nama}")
    @Transactional
    public Response update(@PathParam("nama") String encodedNama, Bahasa bahasaBaru) {
        String nama = URLDecoder.decode(encodedNama, StandardCharsets.UTF_8);
        Bahasa bahasa = Bahasa.findByNama(nama);
        if (bahasa == null) return Response.status(Response.Status.NOT_FOUND).build();

        bahasa.nama = bahasaBaru.nama;
        bahasa.penemu = bahasaBaru.penemu;
        return Response.ok().build();
    }

    @DELETE
    @Path("/{nama}")
    @Transactional
    public Response delete(@PathParam("nama") String encodedNama) {
        String nama = URLDecoder.decode(encodedNama, StandardCharsets.UTF_8);
        boolean deleted = Bahasa.deleteByNama(nama);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
