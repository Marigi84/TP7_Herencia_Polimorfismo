
import Kata1.Vehiculos.HerencaBasica.Auto;
import Kata1.Vehiculos.HerencaBasica.Vehiculo;
import Kata2.Figuras.MetodosAbtractos.Circulo;
import Kata2.Figuras.MetodosAbtractos.Figura;
import Kata2.Figuras.MetodosAbtractos.Rectangulo;
import Kata3.Empleado.Polimorfismo.Empleado;
import Kata3.Empleado.Polimorfismo.EmpleadoPlanta;
import Kata3.Empleado.Polimorfismo.EmpleadoTemporal;
import Kata4.Animales.ComportamientoSoebreescrito.Animal;
import Kata4.Animales.ComportamientoSoebreescrito.Gato;
import Kata4.Animales.ComportamientoSoebreescrito.Perro;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Clase principal general del Trabajo Práctico 7 - Herencia y Polimorfismo.
 * Permite ejecutar las cuatro Katas desde un solo menú interactivo.
 */
public class Principal {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== TRABAJO PRÁCTICO 7 - HERENCIA Y POLIMORFISMO ===");
            System.out.println("1. Kata 1 - Vehículos");
            System.out.println("2. Kata 2 - Figuras");
            System.out.println("3. Kata 3 - Empleados");
            System.out.println("4. Kata 4 - Animales");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> ejecutarKata1();
                case 2 -> ejecutarKata2();
                case 3 -> ejecutarKata3();
                case 4 -> ejecutarKata4();
                case 0 -> System.out.println("\nGracias por usar el programa. ¡Hasta luego!");
                default -> System.out.println("Opción inválida, intente nuevamente.");
            }

        } while (opcion != 0);

        sc.close();
    }

    // ======================
    // Métodos para cada Kata
    // ======================

    private static void ejecutarKata1() {
        System.out.println("\n--- Kata 1: Vehículos ---");
        Vehiculo auto1 = new Auto("Toyota", "Corolla", 4);
        Vehiculo auto2 = new Auto("Fiat", "Cronos", 5);

        auto1.mostrarInfo();
        auto2.mostrarInfo();
    }

    private static void ejecutarKata2() {
        System.out.println("\n--- Kata 2: Figuras ---");
        Figura[] figuras = new Figura[] {
                new Circulo("Círculo Principal", 3.5),
                new Rectangulo("Rectángulo Azul", 4, 6),
                new Circulo("Círculo Secundario", 2)
        };
        for (Figura f : figuras) {
            System.out.println(getNombre() + " área = " + f.calcularArea());
        }
    }

    private static void ejecutarKata3() {
        System.out.println("\n--- Kata 3: Empleados ---");
        Empleado[] empleados = new Empleado[] {
                new EmpleadoPlanta("Ana", "Planta", 500000, 80000),
                new EmpleadoTemporal("Luis", "Temporal", 120, 2500),
                new EmpleadoPlanta("Carlos", "Planta", 600000, 120000)
        };
        for (Empleado e : empleados) {
            System.out.println(e.getNombre() + " (" + e.getTipo() + ") cobra $" + e.calcularSueldo());
        }
    }

    private static void ejecutarKata4() {
        System.out.println("\n--- Kata 4: Animales ---");
        Animal[] animales = new Animal[] {
                new Perro("Toby", "Labrador"),
                new Gato("Mishi", "Blanco"),
                new Perro("Luna", "Caniche")
        };
        for (Animal a : animales) {
            a.hacerSonido();
        }
    }

    private static String getNombre() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
