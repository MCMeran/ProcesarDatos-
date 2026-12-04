/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package procesardatos;

/**
 *
 * @author mikim
 */
public class ProcesarDatos {


    // Atributos privados (encapsulamiento)
    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestre;

    /**
     * Recibe los datos desde la GUI y los almacena.
     */
    public void capturarDatos(String matricula, String nombres,
                              String apellidos, String cuatrimestre) {
        this.matricula = matricula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cuatrimestre = cuatrimestre;
    }

    /**
     * Devuelve los datos almacenados en formato legible.
     */
    public String presentarDatos() {
        return "DATOS DEL PARTICIPANTE\n"
             + "----------------------------------\n"
             + "Matrícula: " + matricula + "\n"
             + "Nombres: " + nombres + "\n"
             + "Apellidos: " + apellidos + "\n"
             + "Cuatrimestre: " + cuatrimestre;
    }

    /**
     * Indica si ya se capturaron datos.
     */
    public boolean hayDatos() {
        return matricula != null;
    }
}
