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
import org.utl.ldsm504.mcchickens.controller.ControllerEmpleado;
import org.utl.ldsm504.mcchickens.model.Empleado;

/**
 *
 * @author natat
 */
@Path("empleado")

public class RESTEmpleado {
    @Path("getall")
    @Produces(MediaType.APPLICATION_JSON)
    @GET
    public Response getAll(){
    /*  PRUEBA EMPLEADO
        String out = """
                     {"prueba" : "Probando Empleado"}
                     """;
        return Response.status(Response.Status.OK).entity(out).build();
    */
    
    ControllerEmpleado cs = new ControllerEmpleado();
        List<Empleado> empleados = null;
        String out = null;
        try {
            empleados = cs.getAll();
            out = new Gson().toJson(empleados);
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
 
