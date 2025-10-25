/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kata4.Animales.ComportamientoSoebreescrito;

/**
 * Clase abstracta que representa un animal genérico.
 * Define la estructura común para todos los animales.
 */
public abstract class Animal {
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    
    // Método abstracto que cada subclase debe redefinir
    public abstract void hacerSonido();
}