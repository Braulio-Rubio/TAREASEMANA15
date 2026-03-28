/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana15;

/**
 *
 * @author USUARIO
 */
import java.util.HashMap; // Importamos la clase para el Diccionario
import java.util.Map;

public class TAREASEMANA15 {

    public static void main(String[] args) {
       // 1. Creación de la colección (Diccionario: Clave = Nombre, Valor = Teléfono)
       HashMap<String, String> agenda = new HashMap<>();
       
       // 2. Agregar datos
       agenda.put("Ana Garcia", "0987654321");
       agenda.put("Luis Lopez", "0991234567");
       agenda.put("Maria Sol", "0911223344");
       
       System.out.println("--- Agenda de Contactos ---");
       
       // 3. Mostrar la información almacenada (Recorrer elementos)
       for (Map.Entry<String, String> contacto : agenda.entrySet()) {
           System.out.println("Nombre: " + contacto.getKey() + " | Teléfono: " + contacto.getValue());
       }
       // 4. Operación básica: Buscar un elemento
       String busqueda = "Ana Garcia";
       if (agenda.containsKey(busqueda)) {
           System.out.println("\nBúsqueda exitosa: El número de " + busqueda + " es " + agenda.get(busqueda));
       }
       // 5. Operación básica: Eliminar un elemento
       System.out.println("\nEliminando a Luis Lopez...");
       agenda.remove("Luis Lopez");
       
       // Mostrar lista actualizada
       System.out.println("Lista final de contactos:");
       System.out.println(agenda);
    }
}
