package com.eam.logica;

import edu.eam.ingesoft.estudiantes.logica.Asignatura;
import edu.eam.ingesoft.estudiantes.logica.Estudiante;
import edu.eam.ingesoft.estudiantes.logica.Nota;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de pruebas para la clase Estudiante.
 * Prueba todas las funcionalidades del sistema académico a través del estudiante.
 */
class EstudianteTest {

    private Estudiante estudiante;

    @BeforeEach
    void setUp() {
        estudiante = new Estudiante("María González", "202315001", 2);
    }

    @Test
    @DisplayName("Test: Constructor con datos válidos")
    void testConstructorValido() {
        assertEquals("María González", estudiante.getNombreCompleto());
        assertEquals("202315001", estudiante.getCodigo());
        assertEquals(2, estudiante.getSemestre());
        assertEquals(0, estudiante.getCantidadAsignaturas());
    }

    @Test
    @DisplayName("Test: Constructor con nombre vacío debe usar valor por defecto")
    void testConstructorNombreVacio() {
        Estudiante est = new Estudiante("", "202315001", 2);
        assertEquals("Sin nombre", est.getNombreCompleto());
        assertEquals("202315001", est.getCodigo());
        assertEquals(2, est.getSemestre());
    }

    @Test
    @DisplayName("Test: Constructor con código vacío debe usar valor por defecto")
    void testConstructorCodigoVacio() {
        Estudiante est = new Estudiante("María González", "", 2);
        assertEquals("María González", est.getNombreCompleto());
        assertEquals("SIN-CODIGO", est.getCodigo());
        assertEquals(2, est.getSemestre());
    }

    @Test
    @DisplayName("Test: Constructor con semestre inválido debe ajustar a 1")
    void testConstructorSemestreInvalido() {
        Estudiante est = new Estudiante("María González", "202315001", 0);
        assertEquals("María González", est.getNombreCompleto());
        assertEquals("202315001", est.getCodigo());
        assertEquals(1, est.getSemestre());
    }

    @Test
    @DisplayName("Test: Agregar asignatura válida")
    void testAgregarAsignatura() {
        assertTrue(estudiante.agregarAsignatura("MAT101", "Cálculo I"));
        assertEquals(1, estudiante.getCantidadAsignaturas());
    }

    @Test
    @DisplayName("Test: No permitir más de 8 asignaturas")
    void testLimiteAsignaturas() {
        for (int i = 1; i <= 8; i++) {
            assertTrue(estudiante.agregarAsignatura("ASIG" + i, "Asignatura " + i));
        }
        assertFalse(estudiante.agregarAsignatura("ASIG9", "Asignatura 9"));
        assertEquals(8, estudiante.getCantidadAsignaturas());
    }

    @Test
    @DisplayName("Test: Calcular promedio general con asignaturas válidas")
    void testCalcularPromedioGeneral() {
        // Crear Cálculo I con notas que dan 3.53
        estudiante.agregarAsignatura("MAT101", "Cálculo I");
        estudiante.agregarNotaAsignatura("MAT101", "Parcial 1", 3.2, 30);
        estudiante.agregarNotaAsignatura("MAT101", "Parcial 2", 3.5, 30);
        estudiante.agregarNotaAsignatura("MAT101", "Examen Final", 3.8, 40);

        // Crear Física I con notas que dan 4.30
        estudiante.agregarAsignatura("FIS101", "Física I");
        estudiante.agregarNotaAsignatura("FIS101", "Quiz 1", 4.0, 10);
        estudiante.agregarNotaAsignatura("FIS101", "Quiz 2", 4.5, 10);
        estudiante.agregarNotaAsignatura("FIS101", "Laboratorio", 4.2, 20);
        estudiante.agregarNotaAsignatura("FIS101", "Parcial", 4.3, 30);
        estudiante.agregarNotaAsignatura("FIS101", "Examen Final", 4.4, 30);

        double promedio = estudiante.calcularPromedioGeneral();
        assertEquals(3.92, promedio, 0.01); // (3.53 + 4.30) / 2 = 3.915
    }

    @Test
    @DisplayName("Test: Calcular promedio con estudiante sin asignaturas")
    void testPromedioSinAsignaturas() {
        assertEquals(0.0, estudiante.calcularPromedioGeneral());
    }

    @Test
    @DisplayName("Test: Clasificar rendimiento - Excelente")
    void testClasificacionExcelente() {
        agregarAsignaturaConNotaFinal(estudiante, "MAT101", "Matemáticas", 4.7);
        agregarAsignaturaConNotaFinal(estudiante, "FIS101", "Física", 4.8);

        assertEquals("Excelente", estudiante.clasificarRendimiento());
    }

    @Test
    @DisplayName("Test: Clasificar rendimiento - Bueno")
    void testClasificacionBueno() {
        agregarAsignaturaConNotaFinal(estudiante, "MAT101", "Matemáticas", 4.2);
        agregarAsignaturaConNotaFinal(estudiante, "FIS101", "Física", 4.1);

        assertEquals("Bueno", estudiante.clasificarRendimiento());
    }

    @Test
    @DisplayName("Test: Clasificar rendimiento - Aceptable")
    void testClasificacionAceptable() {
        agregarAsignaturaConNotaFinal(estudiante, "MAT101", "Matemáticas", 3.7);
        agregarAsignaturaConNotaFinal(estudiante, "FIS101", "Física", 3.6);

        assertEquals("Aceptable", estudiante.clasificarRendimiento());
    }

    @Test
    @DisplayName("Test: Clasificar rendimiento - Regular")
    void testClasificacionRegular() {
        agregarAsignaturaConNotaFinal(estudiante, "MAT101", "Matemáticas", 3.2);
        agregarAsignaturaConNotaFinal(estudiante, "FIS101", "Física", 3.3);

        assertEquals("Regular", estudiante.clasificarRendimiento());
    }

    @Test
    @DisplayName("Test: Clasificar rendimiento - Deficiente")
    void testClasificacionDeficiente() {
        agregarAsignaturaConNotaFinal(estudiante, "MAT101", "Matemáticas", 2.5);
        agregarAsignaturaConNotaFinal(estudiante, "FIS101", "Física", 2.8);

        assertEquals("Deficiente", estudiante.clasificarRendimiento());
    }

    @Test
    @DisplayName("Test: Contar aprobadas")
    void testContarAprobadas() {
        agregarAsignaturaConNotaFinal(estudiante, "ASIG1", "Aprobada 1", 4.0);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG2", "Aprobada 2", 3.5);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG3", "Reprobada 1", 2.8);

        assertEquals(2, estudiante.contarAprobadas());
    }

    @Test
    @DisplayName("Test: Contar reprobadas")
    void testContarReprobadas() {
        agregarAsignaturaConNotaFinal(estudiante, "ASIG1", "Aprobada 1", 4.0);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG2", "Aprobada 2", 3.5);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG3", "Reprobada 1", 2.8);

        assertEquals(1, estudiante.contarReprobadas());
    }

    @Test
    @DisplayName("Test: Contar aprobadas solo cuenta asignaturas completas (100%)")
    void testContarAprobadasSoloCompletas() {
        agregarAsignaturaConNotaFinal(estudiante, "ASIG1", "Aprobada completa", 4.0);

        // Agregar asignatura aprobada pero incompleta (solo 50%)
        estudiante.agregarAsignatura("ASIG2", "Aprobada incompleta");
        estudiante.agregarNotaAsignatura("ASIG2", "Parcial", 4.5, 50); // Solo 50%

        // Solo debe contar la completa
        assertEquals(1, estudiante.contarAprobadas());
    }

    @Test
    @DisplayName("Test: Contar reprobadas solo cuenta asignaturas completas (100%)")
    void testContarReprobadasSoloCompletas() {
        agregarAsignaturaConNotaFinal(estudiante, "ASIG1", "Reprobada completa", 2.5);

        // Agregar asignatura reprobada pero incompleta (solo 50%)
        estudiante.agregarAsignatura("ASIG2", "Reprobada incompleta");
        estudiante.agregarNotaAsignatura("ASIG2", "Parcial", 2.0, 50); // Solo 50%

        // Solo debe contar la completa
        assertEquals(1, estudiante.contarReprobadas());
    }

    @Test
    @DisplayName("Test: Estado académico - Regular (sin reprobadas)")
    void testEstadoAcademicoRegular() {
        agregarAsignaturaConNotaFinal(estudiante, "ASIG1", "Asignatura 1", 4.0);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG2", "Asignatura 2", 3.5);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG3", "Asignatura 3", 4.2);

        assertEquals("Regular", estudiante.determinarEstadoAcademico());
    }

    @Test
    @DisplayName("Test: Estado académico - Advertencia")
    void testEstadoAcademicoAdvertencia() {
        // 4 materias: 3 aprobadas, 1 reprobada (25% reprobadas, no más de la mitad)
        agregarAsignaturaConNotaFinal(estudiante, "ASIG1", "Aprobada 1", 4.0);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG2", "Aprobada 2", 3.5);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG3", "Aprobada 3", 3.8);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG4", "Reprobada 1", 2.5);

        assertEquals("Advertencia", estudiante.determinarEstadoAcademico());
    }

    @Test
    @DisplayName("Test: Estado académico - Prueba Académica")
    void testEstadoAcademicoPruebaAcademica() {
        // 5 materias: 2 aprobadas, 3 reprobadas (60% reprobadas, más de la mitad)
        agregarAsignaturaConNotaFinal(estudiante, "ASIG1", "Aprobada 1", 3.2);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG2", "Aprobada 2", 3.5);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG3", "Reprobada 1", 2.5);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG4", "Reprobada 2", 2.8);
        agregarAsignaturaConNotaFinal(estudiante, "ASIG5", "Reprobada 3", 2.3);

        assertEquals("Prueba Académica", estudiante.determinarEstadoAcademico());
    }

    @Test
    @DisplayName("Test: Encontrar mejor asignatura")
    void testEncontrarMejorAsignatura() {
        agregarAsignaturaConNotaFinal(estudiante, "MAT101", "Matemáticas", 3.5);
        agregarAsignaturaConNotaFinal(estudiante, "FIS101", "Física", 4.8);
        agregarAsignaturaConNotaFinal(estudiante, "QUI101", "Química", 3.2);

        Asignatura resultado = estudiante.encontrarMejorAsignatura();
        assertNotNull(resultado);
        assertEquals("Física", resultado.getNombre());
        assertEquals(4.8, resultado.calcularNotaFinal(), 0.01);
    }

    @Test
    @DisplayName("Test: Encontrar peor asignatura")
    void testEncontrarPeorAsignatura() {
        agregarAsignaturaConNotaFinal(estudiante, "MAT101", "Matemáticas", 3.5);
        agregarAsignaturaConNotaFinal(estudiante, "FIS101", "Física", 4.8);
        agregarAsignaturaConNotaFinal(estudiante, "QUI101", "Química", 2.5);

        Asignatura resultado = estudiante.encontrarPeorAsignatura();
        assertNotNull(resultado);
        assertEquals("Química", resultado.getNombre());
        assertEquals(2.5, resultado.calcularNotaFinal(), 0.01);
    }

    @Test
    @DisplayName("Test: Encontrar mejor nota individual")
    void testEncontrarMejorNotaIndividual() {
        estudiante.agregarAsignatura("MAT101", "Matemáticas");
        estudiante.agregarNotaAsignatura("MAT101", "Parcial", 3.5, 50);
        estudiante.agregarNotaAsignatura("MAT101", "Final", 4.0, 50);

        estudiante.agregarAsignatura("FIS101", "Física");
        estudiante.agregarNotaAsignatura("FIS101", "Quiz", 4.8, 30);
        estudiante.agregarNotaAsignatura("FIS101", "Examen", 4.2, 70);

        assertEquals(4.8, estudiante.encontrarMejorNotaIndividual(), 0.01);
    }

    @Test
    @DisplayName("Test: Encontrar peor nota individual")
    void testEncontrarPeorNotaIndividual() {
        estudiante.agregarAsignatura("MAT101", "Matemáticas");
        estudiante.agregarNotaAsignatura("MAT101", "Parcial", 3.5, 50);
        estudiante.agregarNotaAsignatura("MAT101", "Final", 4.0, 50);

        estudiante.agregarAsignatura("FIS101", "Física");
        estudiante.agregarNotaAsignatura("FIS101", "Quiz", 2.3, 30);
        estudiante.agregarNotaAsignatura("FIS101", "Examen", 4.2, 70);

        assertEquals(2.3, estudiante.encontrarPeorNotaIndividual(), 0.01);
    }

    @Test
    @DisplayName("Test: Caso completo - María González del ejemplo")
    void testCasoCompletoMariaGonzalez() {
        Estudiante maria = new Estudiante("María González", "202315001", 2);

        // Cálculo I: 3.53
        maria.agregarAsignatura("MAT101", "Cálculo I");
        maria.agregarNotaAsignatura("MAT101", "Parcial 1", 3.2, 30);
        maria.agregarNotaAsignatura("MAT101", "Parcial 2", 3.5, 30);
        maria.agregarNotaAsignatura("MAT101", "Examen Final", 3.8, 40);

        // Física I: 4.30
        maria.agregarAsignatura("FIS101", "Física I");
        maria.agregarNotaAsignatura("FIS101", "Quiz 1", 4.0, 10);
        maria.agregarNotaAsignatura("FIS101", "Quiz 2", 4.5, 10);
        maria.agregarNotaAsignatura("FIS101", "Laboratorio", 4.2, 20);
        maria.agregarNotaAsignatura("FIS101", "Parcial", 4.3, 30);
        maria.agregarNotaAsignatura("FIS101", "Examen Final", 4.4, 30);

        // Programación I: 2.91
        maria.agregarAsignatura("PROG101", "Programación I");
        maria.agregarNotaAsignatura("PROG101", "Talleres", 2.8, 20);
        maria.agregarNotaAsignatura("PROG101", "Parcial", 2.5, 30);
        maria.agregarNotaAsignatura("PROG101", "Proyecto", 3.2, 50);

        // Inglés I: 4.65
        maria.agregarAsignatura("ING101", "Inglés I");
        maria.agregarNotaAsignatura("ING101", "Oral", 4.5, 25);
        maria.agregarNotaAsignatura("ING101", "Escrito", 4.8, 25);
        maria.agregarNotaAsignatura("ING101", "Parcial", 4.6, 30);
        maria.agregarNotaAsignatura("ING101", "Final", 4.7, 20);

        // Verificar cálculos
        assertEquals(3.85, maria.calcularPromedioGeneral(), 0.01);
        assertEquals("Aceptable", maria.clasificarRendimiento());

        assertEquals(3, maria.contarAprobadas()); // Aprobadas
        assertEquals(1, maria.contarReprobadas()); // Reprobadas

        assertEquals("Advertencia", maria.determinarEstadoAcademico());

        Asignatura mejor = maria.encontrarMejorAsignatura();
        assertEquals("Inglés I", mejor.getNombre());
        assertEquals(4.65, mejor.calcularNotaFinal(), 0.01);

        Asignatura peor = maria.encontrarPeorAsignatura();
        assertEquals("Programación I", peor.getNombre());
        assertEquals(2.91, peor.calcularNotaFinal(), 0.01);

        assertEquals(4.8, maria.encontrarMejorNotaIndividual(), 0.01);
        assertEquals(2.5, maria.encontrarPeorNotaIndividual(), 0.01);
    }

    @Test
    @DisplayName("Test: Generar reporte completo no debe lanzar excepciones")
    void testMostrarReporteCompleto() {
        agregarAsignaturaConNotaFinal(estudiante, "MAT101", "Matemáticas", 4.0);
        String reporte = estudiante.mostrarReporteCompleto();

        assertNotNull(reporte);
        assertTrue(reporte.contains("María González"));
        assertTrue(reporte.contains("202315001"));
        assertTrue(reporte.contains("Matemáticas"));
    }

    @Test
    @DisplayName("Test: Validar que asignatura con porcentajes inválidos no afecte promedio")
    void testAsignaturaConPorcentajesInvalidos() {
        agregarAsignaturaConNotaFinal(estudiante, "ASIG1", "Válida", 4.0);

        estudiante.agregarAsignatura("ASIG2", "Inválida");
        estudiante.agregarNotaAsignatura("ASIG2", "Parcial", 4.0, 50); // Solo 50%, no suma 100%

        // Solo debe contar la asignatura válida
        assertEquals(4.0, estudiante.calcularPromedioGeneral(), 0.01);
    }

    // Método auxiliar para agregar asignaturas con una nota final específica al estudiante
    private void agregarAsignaturaConNotaFinal(Estudiante est, String codigo, String nombre, double notaFinal) {
        est.agregarAsignatura(codigo, nombre);
        est.agregarNotaAsignatura(codigo, "Evaluación", notaFinal, 100);
    }
}
