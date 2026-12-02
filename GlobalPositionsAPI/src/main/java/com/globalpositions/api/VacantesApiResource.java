package com.globalpositions.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

@Path("/api/v1/vacantes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class VacantesApiResource {

    private static final List<VacanteApi> VACANTES = new ArrayList<>();
    private static int secuencia = 1;

    static {
        VACANTES.add(new VacanteApi(secuencia++, "Backend Java Developer", "MapleTech", "Canada", "Remota", 5800.0, "CAD"));
        VACANTES.add(new VacanteApi(secuencia++, "QA Automation Engineer", "IberiaSoft", "Espana", "Hibrida", 3600.0, "EUR"));
    }

    @GET
    public Response listarVacantes() {
        return Response.ok(VACANTES).build();
    }

    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") int id) {
        for (VacanteApi v : VACANTES) {
            if (v.getId() == id) {
                return Response.ok(v).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("{\"error\": \"No existe una vacante con id " + id + "\"}")
                .build();
    }

    @POST
    public Response crearVacante(VacanteApi nueva) {
        if (nueva == null || nueva.getTitulo() == null || nueva.getTitulo().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"El titulo de la vacante es obligatorio\"}")
                    .build();
        }
        nueva.setId(secuencia++);
        VACANTES.add(nueva);
        return Response.status(Response.Status.CREATED).entity(nueva).build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizarVacante(@PathParam("id") int id, VacanteApi datos) {
        for (VacanteApi v : VACANTES) {
            if (v.getId() == id) {
                v.setTitulo(datos.getTitulo());
                v.setEmpresa(datos.getEmpresa());
                v.setPais(datos.getPais());
                v.setModalidad(datos.getModalidad());
                v.setSalarioOrigen(datos.getSalarioOrigen());
                v.setMoneda(datos.getMoneda());
                return Response.ok(v).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("{\"error\": \"Vacante no encontrada para actualizar\"}")
                .build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminarVacante(@PathParam("id") int id) {
        for (int i = 0; i < VACANTES.size(); i++) {
            if (VACANTES.get(i).getId() == id) {
                VACANTES.remove(i);
                return Response.ok("{\"mensaje\": \"Vacante eliminada correctamente\"}").build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("{\"error\": \"Vacante no encontrada para eliminar\"}")
                .build();
    }
}
