/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kata2.Figuras.MetodosAbtractos;

/**
 * Clase abstracta que representa una figura geométrica.
 * Define la estructura común y obliga a las subclases a implementar el método calcularArea().
 */
public abstract class Figura {
    private String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    
    // Método abstracto que cada figura concreta debe obigadamente implementar
    public abstract double calcularArea();
}