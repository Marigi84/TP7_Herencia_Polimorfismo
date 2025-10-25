/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kata2.Figuras.MetodosAbtractos;

/**
 * Subclase que representa un círculo.
 * Implementa el método calcularArea() según la fórmula del área del círculo.
 */
public class Circulo extends Figura {
    private double radio;

    public Circulo(String nombre, double radio) {
        super(nombre); // recibe y pasa el nombre al constructor de la superclase
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }
    
    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }
}
