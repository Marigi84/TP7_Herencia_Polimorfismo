/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kata3.Empleado.Polimorfismo;

/**
 * Subclase que representa a un empleado temporal. Calcula su sueldo según las
 * horas trabajadas y el valor por hora.
 */
public class EmpleadoTemporal extends Empleado {

    private int horasTrabajadas;
    private double valorHora;

    public EmpleadoTemporal(String nombre, String tipo,
            int horasTrabajadas, double valorHora) {
        super(nombre, tipo);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    @Override
    public double calcularSueldo() {
        return horasTrabajadas * valorHora;
    }
}
