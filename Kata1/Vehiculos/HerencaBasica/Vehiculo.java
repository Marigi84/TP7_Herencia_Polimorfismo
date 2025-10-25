/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kata1.Vehiculos.HerencaBasica;

/**
 * Clase abstracta base que representa un vehículo genérico. Aplica herencia y
 * encapsulamiento.
 */
public abstract class Vehiculo {

    private String marca;
    private String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    // Getters y setters (encapsulamiento)
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    
    // Método común
    public void mostrarInfo() {
        System.out.println("Vehículo: " + marca + " " + modelo);
    }
}
