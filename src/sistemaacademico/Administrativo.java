/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaacademico;

public class Administrativo extends Persona {
    private String departamento;
    private String puesto;

    public Administrativo(String nombre, int edad, String departamento, String puesto) {
        super(nombre, edad);
        this.departamento = departamento;
        this.puesto = puesto;
    }

    public void mostrarDatosAdministrativo() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Departamento: " + departamento);
        System.out.println("Puesto: " + puesto);
    }

    public void realizarGestion() {
        System.out.println("El administrativo " + getNombre() +
                           " está realizando gestiones en el departamento de " + departamento + ".");
    }
}
