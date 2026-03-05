/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.ldsm504.mcchickens.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.utl.ldsm504.mcchickens.db.ConexionMySQL;
import org.utl.ldsm504.mcchickens.db.DataSucursal;
import org.utl.ldsm504.mcchickens.model.Empleado;
import org.utl.ldsm504.mcchickens.model.Sucursal;

/**
 *
 * @author natat
 */
public class ControllerSucursal {
public List<Sucursal> getAll(){
    List<Sucursal> sucursales = new ArrayList<>();
    
    String query="SELECT * FROM v_sucursales;";
         ConexionMySQL con = new ConexionMySQL();
         try{
             Connection conexion=con.open();
             PreparedStatement pstm =  conexion.prepareStatement(query);
             ResultSet rs =pstm.executeQuery();
             while(rs.next()){
                 Sucursal s=new Sucursal();
                                  
                 s.setPlaza(rs.getString("plaza"));
                 s.setDomicilio(rs.getString("domicilio"));
                 s.setLatitud(rs.getDouble("latitud"));
                 s.setLongitud(rs.getDouble("longitud"));
                 s.setIdSucursal(rs.getInt("idSucursal"));
               
                 sucursales.add(s);               
                 
             }
             rs.close();
             conexion.close();
         }catch (Exception e){
             
             
         }
         return sucursales;
    }

    public void insert(Sucursal s){

    }

      public void update(Sucursal s){

    }

      public void delete(Sucursal s){

    }
 
}
