/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kata3.Empleado.Polimorfismo;

/**
 * Clase abstracta que representa a un empleado genérico. Define estructura y
 * comportamiento común para todas las categorías.
 */
public abstract class Empleado {

    private String nombre;
    private String tipo;   // Ejemplo: Planta, Temporal

    public Empleado(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    // Método abstracto que cada subclase debe redefinir
    public abstract double calcularSueldo();
}
