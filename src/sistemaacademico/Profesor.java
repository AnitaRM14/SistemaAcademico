/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaacademico;

public class Profesor extends Persona {
    private String asignatura;
    private double salario;

    public Profesor(String nombre, int edad, String asignatura, double salario) {
        super(nombre, edad);
        this.asignatura = asignatura;
        this.salario = salario;
    }

    public void mostrarDatosProfesor() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Asignatura: " + asignatura);
        System.out.println("Salario: " + salario);
    }

    public void impartirClase() {
        System.out.println(getNombre() + " está impartiendo la clase de " + asignatura + ".");
    }
}

