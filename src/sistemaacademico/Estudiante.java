/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaacademico;

public class Estudiante extends Persona {
    private String matricula;
    private String carrera;

    public Estudiante(String nombre, int edad, String matricula, String carrera) {
        super(nombre, edad);
        this.matricula = matricula;
        this.carrera = carrera;
    }

    public void mostrarDatosEstudiante() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Matrícula: " + matricula);
        System.out.println("Carrera: " + carrera);
    }

    public void estudiar() {
        System.out.println(getNombre() + " está estudiando la carrera de " + carrera + ".");
    }
}
