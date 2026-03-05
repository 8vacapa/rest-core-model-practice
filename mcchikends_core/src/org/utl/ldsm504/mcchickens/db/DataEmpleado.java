/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.ldsm504.mcchickens.db;

import java.util.ArrayList;
import java.util.List;
import org.utl.ldsm504.mcchickens.model.Empleado;
import org.utl.ldsm504.mcchickens.model.Sucursal;

/**
 *
 * @author natat
 */
public class DataEmpleado {

    
    public List<Empleado> buildEmpleado(){
        List<Empleado> empleados= new ArrayList<>();
        DataSucursal ds = new DataSucursal(); //traer sucurslaes creadas
        List<Sucursal> sucursales = ds.buildSuc(); //ejecita el metodo crear sucursal
        
        Empleado e1 = new Empleado(1, "Marcos","Huerta", "479345463", sucursales.get(0));
        empleados.add(e1);
        Empleado e2= new Empleado(2, "Juan", "Sanchez", "477245009" , sucursales.get(1));
        empleados.add(e2);
        Empleado e3= new Empleado(3, "Lucia", "Marquez", "479323300", sucursales.get(2));
        empleados.add(e3);
        Empleado e4= new Empleado(4, "Marta", "Pérez", "479215096", sucursales.get(3));
        empleados.add(e4);
        Empleado e5= new Empleado(5, "Juka", "Lozano", "479118374", sucursales.get(0));
        empleados.add(e5);
        Empleado e6= new Empleado(6, "Mariano", "Martínez", "479215096", sucursales.get(3));
        empleados.add(e6);
        
        
        
        return empleados;
    }
    
}
