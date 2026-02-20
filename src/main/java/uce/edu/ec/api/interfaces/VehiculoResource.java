package uce.edu.ec.api.interfaces;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.ec.api.application.VehiculoService;
import uce.edu.ec.api.application.representation.VehiculoRepresentation;

@Path("/vehiculos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VehiculoResource {
    @Inject
    private VehiculoService vehiculoService;

    @POST
    @RolesAllowed("admin")
    public Response guardarVehiculo(VehiculoRepresentation vehiculo) {
        VehiculoRepresentation resultado = vehiculoService.guardar(vehiculo);
        return Response.status(Response.Status.CREATED).entity(resultado).build();
    }

    @GET
    public Response listarVehiculos() {
        return Response.ok(vehiculoService.listarVehiculos()).build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    public Response eliminarVehiculo(@PathParam("id") Integer id) {
        vehiculoService.eliminar(id);
        return Response.noContent().build();
    }
}
