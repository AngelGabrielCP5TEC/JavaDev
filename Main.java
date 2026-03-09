import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {

    public static double notaMinima= 6.0;
    public static ArrayList<Estudiante> estudiantes;
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        estudiantes = new ArrayList<>();
        /*
        estudiantes.add(new EstudianteRegular("Ana", 20, 7.5));
        estudiantes.add(new EstudianteBecado("Luis", 22, 5.8));
        estudiantes.add(new EstudianteRegular("Carlos", 19, 9.0));
        */

        boolean salir = false;
        while(!salir) {
            //Menú
            System.out.println("\n\n" +
                                "== Sistema Estudiantil v1.0 ==\n" +
                                "=============================== \n" +
                                "1. Registrar estudiante \n" +
                                "2. Ver calificaciones \n" +
                                "3. Ver estadisticas \n" +
                                "4. Buscar estudiante \n" +
                                "5. Mostrar tabla de estudiantes \n" +
                                "6. Ordenar estudiantes por nota \n" +
                                "7. Salir \n" +
                                "=============================== \n\n" +
                                "Opción seleccionada: "

            );
            int opcion = -1;
            boolean opcionValida = false;
            while (!opcionValida) {
                try {
                    opcion = Integer.parseInt(sc.nextLine());
                    if (opcion >= 1 && opcion <= 7) {
                        opcionValida = true;
                    } else {
                        System.out.println("Opción no válida. Por favor, seleccione una opción entre 1 y 7.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada no válida. Por favor, ingrese un número.");
                }
            }

            switch (opcion) {
                case 1:
                    registrarEstudiate();
                    break;
                case 2:
                    verCalificaciones();
                    break;
                case 3:
                    verEstadisticas();
                    break;
                case 4:
                    buscarEstudiante();
                    break;
                case 5:
                    mostrarTablaEstudiantes();
                    break;
                case 6:
                    ordenarEstudiantes();
                    break;
                case 7:
                    System.out.println("Saliendo del sistema...");
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, seleccione una opción del menú.");
            }
        }
    }


    //Opciones de consola
    public static void registrarEstudiate(){
        System.out.println("=== Registro de estudiante ==="); 
        System.out.print("Nombre: "); 
        String nombre = sc.nextLine(); 

        int edad = -1;
        boolean edadValida = false;
        while (!edadValida) {
            System.out.print("Edad: "); 
            try {
                edad = Integer.parseInt(sc.nextLine());
                if (edad > 0 && edad <= 120) {
                    edadValida = true;
                } else {
                    System.out.println("Edad inválida. Por favor, ingrese una edad entre 1 y 120.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número para la edad.");
            }
        }

        boolean notaValida = false;
        double nota = 0;

        while (!notaValida) {
            System.out.print("Nota: "); 
            try {
                nota = Double.parseDouble(sc.nextLine()); 
                if (nota >= 0 && nota <= 10) {
                    notaValida = true;
                } else {
                    System.out.println("Nota inválida. Por favor, ingrese una nota entre 0 y 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número para la nota.");
            }
        }

        
        int tipo = -1;
        boolean tipoValido = false;
        while (!tipoValido) {
            System.out.print("Tipo (1=Regular, 2=Becado): "); 
            try {
                tipo = Integer.parseInt(sc.nextLine()); 
                if (tipo == 1 || tipo == 2) {
                    tipoValido = true;
                } else {
                    System.out.println("Tipo inválido. Por favor, ingrese 1 para Regular o 2 para Becado.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número para el tipo.");
            }
        }
        
        if (tipo == 1) { 
            estudiantes.add(new EstudianteRegular(nombre, edad, nota)); 
        } else { 
            estudiantes.add(new EstudianteBecado(nombre, edad, nota)); 
        }
    }

    public static void verCalificaciones(){
        System.out.println("=== Calificaciones de los estudiantes ===");
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
        } else {
            System.out.printf("%-20s %-5s %-10s %-10s%n", "Nombre", "Edad", "Nota", "Tipo");
            System.out.println("------------------------------------------------------------");
            for (Estudiante est : estudiantes) {
                System.out.printf("%-20s %-5d %-10.2f %-10s%n", est.getNombre(), est.getEdad(), est.getNota(), est.obtenerTipo());
            }
        }
    }

    public static void verEstadisticas(){
        System.out.println("=== Estadísticas de calificaciones ===");
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
        } else {
            System.out.println("Número de estudiantes: " + estudiantes.size());
            System.out.println("Promedio: " + calcularPromedio());
            System.out.println("Nota más alta: " + notaMasAlta());
            System.out.println("Nota más baja: " + notaMasBaja());
            System.out.println("Número de aprobados: " + contarAprobados());
        }
    }

    public static void buscarEstudiante(){
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        System.out.print("Ingrese el nombre del estudiante a buscar: ");
        String nombreBuscado = sc.nextLine();
        boolean encontrado = false;

        for (Estudiante est : estudiantes) {
            if (est.getNombre().equalsIgnoreCase(nombreBuscado)) {
                System.out.println("Estudiante encontrado: " + est.getNombre() + ", Nota: " + est.getNota());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Estudiante no encontrado.");
        }
    }

    public static void mostrarTablaEstudiantes(){
        System.out.println("=== Tabla de estudiantes ===");
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
        } else {
            System.out.printf("%-20s %-5s %-10s %-10s %-10s%n", "Nombre", "Edad", "Nota", "Tipo", "Estado");
            System.out.println("------------------------------------------------------------------");
            for (Estudiante est : estudiantes) {
                System.out.printf("%-20s %-5d %-10.2f %-10s %-10s%n", est.getNombre(), est.getEdad(), est.getNota(), est.obtenerTipo(), est.obtenerEstado());
            }
        }
    }

    public static void ordenarEstudiantes(){
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes para ordenar.");
        } else {
            Collections.sort(estudiantes, Comparator.comparing(Estudiante::getNota).reversed());
            System.out.println("Estudiantes ordenados por nota de mayor a menor.");

            for(Estudiante est : estudiantes) {
                System.out.println(est.getNombre() + " - Nota: " + est.getNota());  
            }
        }
    }









    //Funciones para estadísticas

    public static double sumarNotas(){
        double suma= 0;
        for (Estudiante est : estudiantes) {  
            suma += est.getNota();
        }
        return suma;
    }

    public static double calcularPromedio() {
        if (estudiantes.isEmpty()) return 0;
        return sumarNotas() / estudiantes.size();
    }

    public static double notaMasAlta(){
        if (estudiantes.isEmpty()) return 0;
        double notaMax=0;
        for (Estudiante est : estudiantes) {  
            if(est.getNota() > notaMax) {
                notaMax= est.getNota(); 
            }
        }
        return notaMax;
    }

    public static double notaMasBaja(){
        if (estudiantes.isEmpty()) return 0;
        double notaMin= 10;
        for (Estudiante est : estudiantes) {  
            if(est.getNota() < notaMin) {
                notaMin= est.getNota(); 
            }
        }
        return notaMin;
    }

    public static int contarAprobados(){
        int numAprobados= 0;
        for(Estudiante est : estudiantes){
            if(est.obtenerEstado().equals("Aprobado")) {
                numAprobados++;
            }
        }
        return numAprobados;
    }
    
}
