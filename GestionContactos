/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea15;

/**
 *
 * @author LENOVO
 */
public class TAREA15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // CREACION DE COLECCION
       String [][] contactos={
           {"Leslie Rueda","0989140484"},
               {"Dylan Rueda" ,"0987456123" },
               {"Domenica Tinizaray","0981446769"}
               
       
       };
    
         // Instanciar Datos
        GestionContactos datos =new GestionContactos();
        
        //Mostrar inforacion almacenada
        System.out.println("---CONTACTOS GUARDADOS---");
        System.out.println(datos.mostrarContacto(contactos[0][0], contactos[0][1]));
        System.out.println(datos.mostrarContacto(contactos[1][0], contactos[1][1]));
        System.out.println(datos.mostrarContacto(contactos[2][0], contactos[2][1]));
        
        //Operacion Basica:Contar contactos
                int total= datos.contarContactos(contactos);
                System.out.println("\nTotal de contactos:"+ total);
                
                
                //Operacion basica Buscar contacto
                System.out.println("\n---BÚSQUEDA DE CONTACTOS---");
                System.out.println(datos.buscarContacto("Dylan Rueda",contactos));
                System.out.println(datos.buscarContacto("Juan Perez",contactos));
                
       }
}
