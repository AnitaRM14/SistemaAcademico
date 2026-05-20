/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemaacademico;

public class SistemaAcademico {
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante(
            "María", 20, "A2024", "Ingeniería en Software"
        );

        Profesor profesor = new Profesor(
            "Carlos", 35, "Programación", 850000
        );

        Administrativo admin1 = new Administrativo(
            "Laura", 45, "Finanzas", "Gerente"
        );

        System.out.println("DATOS DEL ESTUDIANTE");
        estudiante.mostrarDatosEstudiante();
        estudiante.estudiar();
        estudiante.presentarse();

        System.out.println();

        System.out.println("DATOS DEL PROFESOR");
        profesor.mostrarDatosProfesor();
        profesor.impartirClase();

        System.out.println();

        System.out.println("DATOS DEL ADMINISTRATIVO");
        admin1.mostrarDatosAdministrativo();
        admin1.realizarGestion();
    }
}

