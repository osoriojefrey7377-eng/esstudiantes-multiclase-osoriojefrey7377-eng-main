package edu.eam.ingesoft.estudiantes.ui;

import edu.eam.ingesoft.estudiantes.logica.Asignatura;
import edu.eam.ingesoft.estudiantes.logica.Estudiante;
import edu.eam.ingesoft.estudiantes.logica.Nota;

import java.util.Scanner;

/**
 * Interfaz de Línea de Comandos (CLI) para el Sistema de Gestión Académica.
 * Permite interactuar con el sistema mediante un menú de opciones.
 */
public class SistemaAcademicoCLI {

    private static Scanner scanner = new Scanner(System.in);
    private static Estudiante estudiante = null;

    public static void main(String[] args) {
        mostrarBienvenida();

        boolean continuar = true;
        while (continuar) {
            mostrarMenuPrincipal();
            int opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> crearEstudiante();
                case 2 -> agregarAsignatura();
                case 3 -> agregarNotaAsignatura();
                case 4 -> mostrarReporte();
                case 5 -> mostrarDetalleAsignatura();
                case 6 -> cargarEjemplo();
                case 0 -> {
                    System.out.println("\n¡Hasta pronto!");
                    continuar = false;
                }
                default -> System.out.println("\nOpción inválida. Intente nuevamente.");
            }
        }

        scanner.close();
    }

    private static void mostrarBienvenida() {
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN ACADÉMICA DE ESTUDIANTES     ║");
        System.out.println("║        Universidad Excelencia Académica            ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("                  MENÚ PRINCIPAL");
        System.out.println("=".repeat(50));
        System.out.println("1. Crear nuevo estudiante");
        System.out.println("2. Agregar asignatura al estudiante");
        System.out.println("3. Agregar nota a una asignatura");
        System.out.println("4. Mostrar reporte completo del estudiante");
        System.out.println("5. Mostrar detalle de una asignatura");
        System.out.println("6. Cargar ejemplo (María González)");
        System.out.println("0. Salir");
        System.out.println("=".repeat(50));
    }

    private static void crearEstudiante() {
        System.out.println("\n--- CREAR NUEVO ESTUDIANTE ---");

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Código: ");
        String codigo = scanner.nextLine();

        int semestre = leerEntero("Semestre: ");

        try {
            estudiante = new Estudiante(nombre, codigo, semestre);
            System.out.println("\n✓ Estudiante creado exitosamente!");
            System.out.println(estudiante);
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    private static void agregarAsignatura() {
        if (!validarEstudianteCreado()) return;

        System.out.println("\n--- AGREGAR ASIGNATURA ---");
        System.out.print("Código de la asignatura (ej: MAT101, PROG201): ");
        String codigo = scanner.nextLine();

        System.out.print("Nombre de la asignatura: ");
        String nombre = scanner.nextLine();

        if (estudiante.agregarAsignatura(codigo, nombre)) {
            System.out.println("\n✓ Asignatura agregada exitosamente!");
            System.out.println("Total de asignaturas: " + estudiante.getCantidadAsignaturas());
        } else {
            System.out.println("\n✗ No se puede agregar más asignaturas (límite: 8)");
        }
    }

    private static void agregarNotaAsignatura() {
        if (!validarEstudianteCreado()) return;

        if (estudiante.getCantidadAsignaturas() == 0) {
            System.out.println("\n✗ No hay asignaturas registradas. Agregue una asignatura primero.");
            return;
        }

        System.out.println("\n--- AGREGAR NOTA A ASIGNATURA ---");
        mostrarAsignaturas();

        int indice = leerEntero("\nSeleccione el número de asignatura: ") - 1;

        if (indice < 0 || indice >= estudiante.getCantidadAsignaturas()) {
            System.out.println("\n✗ Asignatura inválida.");
            return;
        }

        Asignatura asignatura = estudiante.getAsignaturas().get(indice);

        System.out.println("\nAsignatura seleccionada: [" + asignatura.getCodigo() + "] " + asignatura.getNombre());
        System.out.println("Notas actuales: " + asignatura.getCantidadNotas() + "/10");

        System.out.print("\nNombre de la evaluación (ej: Parcial 1, Quiz, Taller): ");
        String nombreNota = scanner.nextLine();

        double valor = leerDouble("Valor de la nota (0.0 - 5.0): ");
        double porcentaje = leerDouble("Porcentaje (ej: 30 para 30%): ");

        if (asignatura.agregarNota(nombreNota, valor, porcentaje)) {
            System.out.println("\n✓ Nota agregada exitosamente!");

                // Mostrar suma de porcentajes actual
                double sumaPorcentajes = 0.0;
                for (Nota n : asignatura.getNotas()) {
                    sumaPorcentajes += n.getPorcentaje();
                }
                System.out.printf("Suma de porcentajes actual: %.2f%%\n", sumaPorcentajes);

                if (Math.abs(sumaPorcentajes - 100.0) < 0.01) {
                    System.out.println("✓ Los porcentajes suman 100%. La asignatura está completa.");
                    System.out.printf("Nota final calculada: %.2f\n", asignatura.calcularNotaFinal());
                } else if (sumaPorcentajes < 100.0) {
                    System.out.printf("⚠ Faltan %.2f%% para completar el 100%%\n", 100.0 - sumaPorcentajes);
                } else {
                    System.out.printf("⚠ Los porcentajes exceden el 100%% por %.2f%%\n", sumaPorcentajes - 100.0);
                }
            } else {
                System.out.println("\n✗ No se puede agregar más notas a esta asignatura (límite: 10)");
            }
    }

    private static void mostrarReporte() {
        if (!validarEstudianteCreado()) return;

        System.out.println(estudiante.mostrarReporteCompleto());
    }

    private static void mostrarDetalleAsignatura() {
        if (!validarEstudianteCreado()) return;

        if (estudiante.getCantidadAsignaturas() == 0) {
            System.out.println("\n✗ No hay asignaturas registradas.");
            return;
        }

        System.out.println("\n--- DETALLE DE ASIGNATURA ---");
        mostrarAsignaturas();

        int indice = leerEntero("\nSeleccione el número de asignatura: ") - 1;

        if (indice < 0 || indice >= estudiante.getCantidadAsignaturas()) {
            System.out.println("\n✗ Asignatura inválida.");
            return;
        }

        Asignatura asignatura = estudiante.getAsignaturas().get(indice);
        System.out.println(asignatura.mostrarDetalle());
    }

    private static void cargarEjemplo() {
        System.out.println("\n--- CARGANDO EJEMPLO: MARÍA GONZÁLEZ ---");

        estudiante = new Estudiante("María González", "202315001", 2);

        // Cálculo I
        estudiante.agregarAsignatura("MAT101", "Cálculo I");
        estudiante.agregarNotaAsignatura("MAT101", "Parcial 1", 3.2, 30);
        estudiante.agregarNotaAsignatura("MAT101", "Parcial 2", 3.5, 30);
        estudiante.agregarNotaAsignatura("MAT101", "Examen Final", 3.8, 40);

        // Física I
        estudiante.agregarAsignatura("FIS101", "Física I");
        estudiante.agregarNotaAsignatura("FIS101", "Quiz 1", 4.0, 10);
        estudiante.agregarNotaAsignatura("FIS101", "Quiz 2", 4.5, 10);
        estudiante.agregarNotaAsignatura("FIS101", "Laboratorio", 4.2, 20);
        estudiante.agregarNotaAsignatura("FIS101", "Parcial", 4.3, 30);
        estudiante.agregarNotaAsignatura("FIS101", "Examen Final", 4.4, 30);

        // Programación I
        estudiante.agregarAsignatura("PROG101", "Programación I");
        estudiante.agregarNotaAsignatura("PROG101", "Talleres", 2.8, 20);
        estudiante.agregarNotaAsignatura("PROG101", "Parcial", 2.5, 30);
        estudiante.agregarNotaAsignatura("PROG101", "Proyecto", 3.2, 50);

        // Inglés I
        estudiante.agregarAsignatura("ING101", "Inglés I");
        estudiante.agregarNotaAsignatura("ING101", "Oral", 4.5, 25);
        estudiante.agregarNotaAsignatura("ING101", "Escrito", 4.8, 25);
        estudiante.agregarNotaAsignatura("ING101", "Parcial", 4.6, 30);
        estudiante.agregarNotaAsignatura("ING101", "Final", 4.7, 20);

        System.out.println("\n✓ Ejemplo cargado exitosamente!");
        System.out.println("Se han creado 4 asignaturas con sus respectivas notas.");
        System.out.println("Use la opción 4 para ver el reporte completo.");
    }

    private static void mostrarAsignaturas() {
        System.out.println("\nAsignaturas registradas:");
        for (int i = 0; i < estudiante.getCantidadAsignaturas(); i++) {
            Asignatura asig = estudiante.getAsignaturas().get(i);
            System.out.printf("%d. %s (%d notas)\n", i + 1, asig.getNombre(), asig.getCantidadNotas());
        }
    }

    private static boolean validarEstudianteCreado() {
        if (estudiante == null) {
            System.out.println("\n✗ Debe crear un estudiante primero (opción 1).");
            return false;
        }
        return true;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("✗ Por favor ingrese un número entero válido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String input = scanner.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("✗ Por favor ingrese un número válido.");
            }
        }
    }
}
