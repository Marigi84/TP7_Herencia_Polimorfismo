/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kata4.Animales.ComportamientoSoebreescrito;

/**
 * Subclase que representa a un perro. Redefine el comportamiento del método
 * hacerSonido().
 */
public class Perro extends Animal {

    private String raza;

    public Perro(String nombre, String raza) {
        super(nombre);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " (" + raza + ") dice: ¡Guau guau!");
    }
}
