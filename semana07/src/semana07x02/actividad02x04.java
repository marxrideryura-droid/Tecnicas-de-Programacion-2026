package semana07x02;
import java.util.Random;
import java.util.Scanner;
public class actividad02x04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random aleatorio = new Random();

        System.out.print("¿Número de Alumnos? ");
        int alumnos = Integer.parseInt(sc.nextLine());
        while (alumnos <= 0) {
            System.out.println("El número de alumnos debe ser positivo.");
            System.out.print("¿Número de Alumnos? ");
            alumnos = Integer.parseInt(sc.nextLine());
        }

        System.out.print("¿Número de Asignaturas? ");
        int asignaturas = Integer.parseInt(sc.nextLine());
        while (asignaturas <= 0) {
            System.out.println("El número de asignaturas debe ser positivo.");
            System.out.print("¿Número de Asignaturas? ");
            asignaturas = Integer.parseInt(sc.nextLine());
        }

        double[][] notas = new double[alumnos][asignaturas];
        for (int a = 0; a < alumnos; a++) {
            for (int s = 0; s < asignaturas; s++) {
                notas[a][s] = aleatorio.nextDouble() * 10;
            }
        }

        int opcion;
        do {
            System.out.println("(0) Salir del programa.");
            System.out.println("(1) Visualizar en consola la matriz de notas.");
            System.out.println("(2) Leer por teclado un alumno y");
            System.out.println("    visualizar en consola la media de este alumno.");
            System.out.println("(3) Leer por teclado una asignatura y");
            System.out.println("    visualizar en consola la media de esta asignatura.");
            System.out.print("¿Opción (0-3)? ");
            opcion = Integer.parseInt(sc.nextLine());

            if (opcion == 1) {
                System.out.println("MATRIZ DE NOTAS:");
                for (int a = 0; a < alumnos; a++) {
                    String linea = "[";
                    for (int s = 0; s < asignaturas; s++) {
                        linea = linea + String.format("%5.2f", notas[a][s]).replace('.', ',');
                        if (s < asignaturas - 1) {
                            linea = linea + "; ";
                        }
                    }
                    System.out.println(linea + "]");
                }
            } else if (opcion == 2) {
                System.out.print("¿Alumno? ");
                int alumno = Integer.parseInt(sc.nextLine());
                while (alumno < 0 || alumno > alumnos - 1) {
                    System.out.println("El alumno debe estar comprendido entre 0 y " + (alumnos - 1) + ".");
                    System.out.print("¿Alumno? ");
                    alumno = Integer.parseInt(sc.nextLine());
                }
                double suma = 0;
                for (int s = 0; s < asignaturas; s++) {
                    suma = suma + notas[alumno][s];
                }
                String media = String.format("%.2f", suma / asignaturas).replace('.', ',');
                System.out.println("Media del Alumno " + alumno + ": " + media);
            } else if (opcion == 3) {
                System.out.print("¿Asignatura? ");
                int asignatura = Integer.parseInt(sc.nextLine());
                while (asignatura < 0 || asignatura > asignaturas - 1) {
                    System.out.println("La asignatura debe estar comprendida entre 0 y " + (asignaturas - 1) + ".");
                    System.out.print("¿Asignatura? ");
                    asignatura = Integer.parseInt(sc.nextLine());
                }
                double suma = 0;
                for (int a = 0; a < alumnos; a++) {
                    suma = suma + notas[a][asignatura];
                }
                String media = String.format("%.2f", suma / alumnos).replace('.', ',');
                System.out.println("Media de la Asignatura " + asignatura + ": " + media);
            } else if (opcion != 0) {
                System.out.println("La opción de menú debe estar comprendida entre 0 y 3.");
            }
        } while (opcion != 0);
    }
}

