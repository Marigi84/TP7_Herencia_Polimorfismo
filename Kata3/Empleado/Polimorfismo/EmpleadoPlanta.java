/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kata3.Empleado.Polimorfismo;

/**
 * Subclase que representa a un empleado de planta. Incluye salario base y
 * adicional por antigüedad.
 */
public class EmpleadoPlanta extends Empleado {

    private double salarioBase;
    private double adicionalAntiguedad;

    public EmpleadoPlanta(String nombre, String tipo,
            double salarioBase, double adicionalAntiguedad) {
        super(nombre, tipo);
        this.salarioBase = salarioBase;
        this.adicionalAntiguedad = adicionalAntiguedad;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public double getAdicionalAntiguedad() {
        return adicionalAntiguedad;
    }

    @Override
    public double calcularSueldo() {
        return salarioBase + adicionalAntiguedad;
    }
}
