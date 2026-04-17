/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.angelmolina.system;
import org.angelmolina.model.Perro;
import org.angelmolina.model.Gato;


/**
 *
 * @author informatica
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("Hola mundo! este es mi primer objeto (aun no esta)");
        //INSTANCIA DEL CLASE pERRO:NEW
        Perro tommy = new Perro();
        Perro perro2 = new Perro();
        System.out.println("Nombre: " +tommy.getNombre()+".");
        tommy.setNombre("Tommy");
        System.out.println("nombre despues del set: " +tommy.getNombre());
        
        System.out.println("color: " +tommy.getColor()+".");
        tommy.setColor("azul");
        System.out.println("color despues del set: " +tommy.getColor());
        
        tommy.ladrar();
        System.out.println("Esta vivoooooooo!");
        
        perro2.setNombre("pepe");
        perro2.setColor("morado");
        
        
        System.out.println("----------------------------------------------------------------------");
        Gato garfield = new Gato();
        
        System.out.println("Nombre: " +garfield.getNombre()+".");
        garfield .setNombre("garfield ");
        System.out.println("nombre despues del set: " +garfield .getNombre());
        
        System.out.println("color: " +garfield .getColor()+".");
       garfield .setColor("rojo");
        System.out.println("color despues del set : " +garfield.getColor());
        
        
       garfield.Mauyar();
        System.out.println("Esta vivoooooooo!");
        System.out.println("----------------------------------------------------------------------");
        
        
        
        
        
        
    }
    
}
