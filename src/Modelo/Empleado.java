/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
class Empleado {
    // Variable de INSTANCIA: Cada empleado tiene su propio nombre
    String nombre;

    // Variable ESTÁTICA: Es compartida por TODOS los empleados
    static int contadorEmpleados = 0;

    // Constructor
    public Empleado(String nombre) {
        this.nombre = nombre;
        // Cada vez que se crea un empleado, aumentamos el contador global
        contadorEmpleados++;
    }

    // Método de INSTANCIA: Necesita un objeto para saber de qué nombre hablar
    public void mostrarNombre() {
        System.out.println("Empleado: " + this.nombre);
    }

    // Método ESTÁTICO: No necesita un objeto. Se llama directo desde la clase.
    public static void mostrarMensajeEmpresa() {
        System.out.println("¡Bienvenidos a TechCorp!");
        // Nota: Aquí NO puedes usar 'this.nombre' porque no hay un objeto asociado.
    }
}


