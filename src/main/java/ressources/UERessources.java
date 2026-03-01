package ressources;

import entities.UniteEnseignement;
import filters.Secured;
import metiers.UniteEnseignementBusiness;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("UE")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UERessources {

    private static UniteEnseignementBusiness UEBusiness =
            new UniteEnseignementBusiness();

    @Secured
    @GET
    @Path("list")
    public List<UniteEnseignement> getAll() {
        return UEBusiness.getListeUE();
    }

    // GET /UE/{code}
    @GET
    @Path("{code}")
    public UniteEnseignement getByCode(@PathParam("code") int code) {
        return UEBusiness.getUEByCode(code);
    }

    // GET /UE/semestre/{semestre}
    @GET
    @Path("semestre/{semestre}")
    public List<UniteEnseignement> getBySemestre(
            @PathParam("semestre") int semestre) {
        return UEBusiness.getUEBySemestre(semestre);
    }

    // POST /UE (secured)
    @POST
    @Path("add")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response add(UniteEnseignement ue) {
        if (ue == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        if (UEBusiness.addUniteEnseignement(ue)) {
            return Response.status(Response.Status.CREATED).build();
        }
        return Response.status(Response.Status.BAD_REQUEST).build();
    }

    // DELETE /UE/{code}
    @DELETE
    @Path("/delete/{code}")
    public Response delete(@PathParam("code") int code) {

        boolean deleted = UEBusiness.deleteUniteEnseignement(code);

        if (deleted) {
            return Response.status(Response.Status.NO_CONTENT).build(); // 204
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
    }

    // PUT /UE/{code}
    @PUT
    @Path("{code}")
    public void update(@PathParam("code") int code,
                       UniteEnseignement ue) {
        ue.setCode(code);
        UEBusiness.updateUniteEnseignement(code, ue);
    }
}
