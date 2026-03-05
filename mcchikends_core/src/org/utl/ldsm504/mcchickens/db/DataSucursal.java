//CLASE Q GENERE OS OBJETOS
package org.utl.ldsm504.mcchickens.db;

import java.util.ArrayList;
import java.util.List;
import org.utl.ldsm504.mcchickens.model.Sucursal;

/**
 *
 * @author natat
 */
public class DataSucursal {
    
    public List<Sucursal> buildSuc(){
    List<Sucursal> sucursales=new ArrayList<>();
    Sucursal s1= new Sucursal("Villas de San Juan(Pollo feliz express)", "N/A", 1, 21.120345, -101.651460);
    sucursales.add(s1);
    Sucursal s2= new Sucursal("San Juan de los Lagos", "Plaza lagos", 1, 21.130264, -101.692412);
    sucursales.add(s2);
    Sucursal s3= new Sucursal("Centro", "N/A", 2, 21.122588, -101.686529);
    sucursales.add(s3);
    Sucursal s4= new Sucursal("Jardines del moral", "N/A", 3, 21.138839, -101.690013);
    sucursales.add(s4);
    
    return sucursales;
}
}
