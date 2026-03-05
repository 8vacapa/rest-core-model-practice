/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.ldsm504.mcchickens.controller;

import java.util.ArrayList;
import java.util.List;
import org.utl.ldsm504.mcchickens.db.ConexionMySQL;
import org.utl.ldsm504.mcchickens.db.DataEmpleado;
import org.utl.ldsm504.mcchickens.model.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.utl.ldsm504.mcchickens.model.Sucursal;

/**
 *
 * @author natat
 */
public class ControllerEmpleado {
     public List<Empleado> getAll(){
    List<Empleado> empleados = new ArrayList<>();
    /* Esto era antes de usar workB
        DataEmpleado ds = new DataEmpleado();
        empleados = ds.buildEmpleado();
        return empleados; */
    String query="SELECT * FROM v_empleados;";
         ConexionMySQL con = new ConexionMySQL();
         try{
             Connection conexion=con.open();
             PreparedStatement pstm =  conexion.prepareStatement(query);
             ResultSet rs =pstm.executeQuery();
             while(rs.next()){
                 Sucursal s=new Sucursal();
                 Empleado e= new Empleado();
                 
                 s.setPlaza(rs.getString("plaza"));
                 s.setDomicilio(rs.getString("domicilio"));
                 s.setLatitud(rs.getDouble("latitud"));
                 s.setLongitud(rs.getDouble("longitud"));
                 s.setIdSucursal(rs.getInt("idSucursal"));
                 
                 e.setSucursal(s);
                 e.setNombre(rs.getString("nombre"));
                 e.setApellido(rs.getString("apellido"));
                 e.setTelefono(rs.getString("telefono"));
                 e.setIdEmpleado(rs.getInt("id_empleado"));
                
                 empleados.add(e);
                 
                 
             }
             rs.close();
             conexion.close();
         }catch (Exception e){
             
             
         }
         return empleados;
    }

    public void insert(Empleado e){

    }

      public void update(Empleado e){

    }

      public void delete(Empleado e){

    }
}
