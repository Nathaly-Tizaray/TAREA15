/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea15;

/**
 *
 * @author LENOVO
 */
class GestionContactos {

    /**
     * Muestra el nombre y número de un contacto
     * @param nombre Nombre del contacto
     * @param numero Número telefónico
     * @return Texto formateado con la información
     */
    public String mostrarContacto(String nombre, String numero) {
        return nombre + " | Número Telefónico: " + numero;
    }
    
    /**
     * Cuenta la cantidad de contactos
     * @param contactos Arreglo bidimensional con los contactos
     * @return Total de contactos
     */
    public int contarContactos(String[][] contactos) {
        return contactos.length;
    }
    
    /**
     * Busca un contacto por nombre
     * @param nombreBuscado Nombre a buscar
     * @param contactos Arreglo bidimensional con los contactos
     * @return Resultado de la búsqueda
     */
    public String buscarContacto(String nombreBuscado, String[][] contactos) {
        for (String[] contacto : contactos) {
            if (contacto[0].equals(nombreBuscado)) {
                return "✅ Encontrado: " + contacto[0] + " - " + contacto[1];
            }
        }
        return "❌ No encontrado: " + nombreBuscado;
    }
}
