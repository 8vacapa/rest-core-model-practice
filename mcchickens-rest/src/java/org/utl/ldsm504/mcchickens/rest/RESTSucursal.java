/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.ldsm504.mcchickens.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.utl.ldsm504.mcchickens.controller.ControllerSucursal;
import org.utl.ldsm504.mcchickens.model.Sucursal;

/**
 *
 * @author natat
 */
        /*String out = """
                     {"prueba" : "Probando sucursal"}
                     """;
        return Response.status(Response.Status.OK).entity(out).build();*/
        
@Path("sucursal")
public class RESTSucursal {

    @Path("getall")
    @Produces(MediaType.APPLICATION_JSON)
    @GET
    public Response getAll() {
        ControllerSucursal cs = new ControllerSucursal();
        List<Sucursal> sucursales = null; //te a
        String out = null;
        try {
            sucursales = cs.getAll();
            out = new Gson().toJson(sucursales);
        } catch (Exception e) {
            out = """
                {"error":"No se puede acceder a la coleccion"}
                """;
        }
        return Response
                    .status(Response.Status.OK)
                    .entity(out)
                    .build();
    }
}
