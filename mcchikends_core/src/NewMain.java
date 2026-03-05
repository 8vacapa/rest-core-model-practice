
import org.utl.ldsm504.mcchickens.db.ConexionMySQL;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author natat
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ConexionMySQL con = new ConexionMySQL();
        try{
            con.open();
            System.out.println("Te has conectado con exito");
        }catch(Exception e){
            System.out.println("Eror de conexion");
        }
    }
    
}
