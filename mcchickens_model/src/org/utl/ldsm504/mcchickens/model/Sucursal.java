
package org.utl.ldsm504.mcchickens.model;

/**
 *
 * @author natat
 */
public class Sucursal {
    private String domicilio, plaza;
    private int idSucursal;
    private double latitud,longitud;

    
    public Sucursal() {
    }

    public Sucursal(String domicilio, String plaza, int idSucursal, double latitud, double longitud) {
        this.domicilio = domicilio;
        this.plaza = plaza;
        this.idSucursal = idSucursal;
        this.latitud = latitud;
        this.longitud = longitud;
        
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getPlaza() {
        return plaza;
    }

    public void setPlaza(String plaza) {
        this.plaza = plaza;
    }

    public int getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(int idSucursal) {
        this.idSucursal = idSucursal;
    }

    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

   @Override
    public String toString() {
        return "--------------" + "Plaza : " + plaza + "\nID  : " + idSucursal + "\nDomicilio : " + domicilio + "\nLatitud : " + latitud + "\nLongitud : " + longitud + '\n';
    }
    
   
    
}
