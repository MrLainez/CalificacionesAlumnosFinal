//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class CalificacionesAlumnos { // Nombre actualizado para coincidir con el archivo

    // Atributos
    private String nombreParticipante;
    private double[] calificaciones;

    // Constructor
    public CalificacionesAlumnos(String nombreParticipante, double[] calificaciones) {
        this.nombreParticipante = nombreParticipante;
        this.calificaciones = calificaciones;
    }

    // Promedio
    public double calcularPromedio(double[] calificacionesArray) {
        double suma = 0;
        for (double nota : calificacionesArray) {
            suma += nota;
        }
        return suma / calificacionesArray.length;
    }

    // Obtener la letra de las calificaciones
    public char obtenerCalificacionFinal(double promedio) {
        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }

    // Impresor de Resultados
    public void imprimirResultados(String nombre, double promedio, char calificacion) {
        System.out.println("\n--- REPORTE FINAL ---");
        System.out.println("Nombre del estudiante: " + nombre);

        for (int i = 0; i < this.calificaciones.length; i++) {
            System.out.println("Calificación " + (i + 1) + ": " + this.calificaciones[i]);
        }

        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacion);
    }

    // Main
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Solicitar Nombre
        System.out.print("Por favor, ingresa el nombre del alumno: ");
        String nombreCapturado = entrada.nextLine();

        // Solicitar Calificaciones
        double[] notasCapturadas = new double[5];
        System.out.println("A continuación, ingresa las 5 calificaciones (0 a 100):");

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingresa la calificación de la materia " + (i + 1) + ": ");
            notasCapturadas[i] = entrada.nextDouble();
        }

        // Objeto Alumno
        CalificacionesAlumnos alumno = new CalificacionesAlumnos(nombreCapturado, notasCapturadas);

        // Promedio y Letras
        double promedio = alumno.calcularPromedio(notasCapturadas);
        char letra = alumno.obtenerCalificacionFinal(promedio);

        // Resultado
        alumno.imprimirResultados(nombreCapturado, promedio, letra);

        entrada.close();
    }
}