/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
public class Main {
    public static void main(String[] args) {
        // 1. Llamar al método estático directamente usando el nombre de la clase
        Empleado.mostrarMensajeEmpresa(); 

        // 2. Crear objetos (instancias)
        Empleado emp1 = new Empleado("Ana");
        Empleado emp2 = new Empleado("Carlos");

        // 3. Mostrar datos de instancia
        emp1.mostrarNombre(); // Imprime: Empleado: Ana
        emp2.mostrarNombre(); // Imprime: Empleado: Carlos

        // 4. Acceder a la variable estática
        // Lo correcto es acceder mediante la Clase, no desde el objeto
        System.out.println("Total de empleados contratados: " + Empleado.contadorEmpleados); // Imprime: 2
    }
}
