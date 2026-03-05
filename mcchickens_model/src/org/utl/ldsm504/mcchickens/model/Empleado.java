
package org.utl.ldsm504.mcchickens.model;

/**
 *
 * @author natat
 */
public class Empleado {
    private int idEmpleado;
    private String nombre,apellido,telefono;
        private Sucursal sucursal; //fk


       public Empleado() {
    }


    public Empleado(int idEmpleado, String nombre, String apellido, String telefono, Sucursal sucursal) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
                this.sucursal = sucursal;

    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Sucursal getSucursal() {
        return sucursal;
    }

    public void setSucursal(Sucursal sucursal) {
        this.sucursal = sucursal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Empleado{" + "idEmpleado :" + idEmpleado + ", nombre : " + nombre + ", apellido :" + apellido + ", telefono :" + telefono + ", sucursal :" + sucursal +'}';
    }
    
    
    }
