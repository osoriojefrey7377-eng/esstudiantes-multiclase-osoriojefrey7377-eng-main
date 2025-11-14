# Instrucciones para Estudiantes

## Objetivo del Ejercicio

Implementar un sistema completo de gestión académica para estudiantes que permita:
- Registrar estudiantes con sus datos personales
- Gestionar asignaturas (máximo 8 por estudiante)
- Registrar notas con ponderación (máximo 10 por asignatura)
- Calcular promedios y determinar estado académico
- Generar reportes completos

## Estructura del Código Ya Implementada

El proyecto viene con las siguientes clases completamente implementadas:

### 1. `Nota.java`
- Representa una evaluación individual
- Atributos: nombre, valor (0.0-5.0), porcentaje
- Método: `calcularContribucion()` - calcula valor ponderado

### 2. `Asignatura.java`
- Representa una materia cursada
- Atributos: nombre, lista de notas (ArrayList)
- Métodos principales:
  - `agregarNota()` - agrega una nota
  - `calcularNotaFinal()` - promedio ponderado
  - `determinarEstado()` - aprobada/reprobada
  - `validarPorcentajes()` - verifica suma de 100%

### 3. `Estudiante.java`
- Representa al estudiante completo
- Atributos: nombre, código, semestre, lista de asignaturas (ArrayList)
- Métodos principales:
  - `agregarAsignatura()` - agrega materia
  - `calcularPromedioGeneral()` - promedio aritmético
  - `clasificarRendimiento()` - Excelente/Bueno/Aceptable/Regular/Deficiente
  - `determinarEstadoAcademico()` - Regular/Advertencia/Prueba Académica
  - `encontrarMejorAsignatura()` - asignatura con mejor nota
  - `encontrarPeorAsignatura()` - asignatura con peor nota
  - `mostrarReporteCompleto()` - genera reporte formateado

## Compilar y Ejecutar

### Compilar el proyecto
```bash
mvn clean compile
```

### Ejecutar los tests
```bash
mvn test
```

### Ejecutar la aplicación CLI
```bash
mvn exec:java -Dexec.mainClass="edu.eam.ingesoft.estudiantes.ui.SistemaAcademicoCLI"
```

### Ejecutar la aplicación GUI
```bash
mvn exec:java -Dexec.mainClass="edu.eam.ingesoft.estudiantes.ui.SistemaAcademicoGUI"
```

### Crear JAR ejecutable
```bash
mvn clean package
java -jar target/sistema-academico-1.0.0-jar-with-dependencies.jar
```

## Puntos Clave de Implementación

### Uso de ArrayList
El proyecto usa **ArrayList** para almacenar:
- Las notas de cada asignatura
- Las asignaturas de cada estudiante

Esto permite flexibilidad en el manejo de colecciones.

### Validaciones Importantes

1. **Notas**: Deben estar entre 0.0 y 5.0
2. **Porcentajes**: Deben sumar exactamente 100% por asignatura
3. **Límites**:
   - Máximo 10 notas por asignatura
   - Máximo 8 asignaturas por estudiante

### Cálculos

1. **Nota Final de Asignatura** (Promedio Ponderado):
   ```
   NotaFinal = Σ(valor × porcentaje/100)
   ```

2. **Promedio General** (Promedio Aritmético):
   ```
   Promedio = Σ(notas finales) / número de asignaturas
   ```

## Ejemplo de Uso Programático

```java
// Crear estudiante
Estudiante maria = new Estudiante("María González", "202315001", 2);

// Crear Cálculo I
Asignatura calculo = new Asignatura("Cálculo I");
calculo.agregarNota(new Nota("Parcial 1", 3.2, 30));
calculo.agregarNota(new Nota("Parcial 2", 3.5, 30));
calculo.agregarNota(new Nota("Examen Final", 3.8, 40));

// Agregar al estudiante
maria.agregarAsignatura(calculo);

// Calcular y mostrar
System.out.println("Nota final: " + calculo.calcularNotaFinal()); // 3.53
System.out.println("Estado: " + calculo.determinarEstado()); // Aprobada
System.out.println(maria.mostrarReporteCompleto());
```

## Casos de Ejemplo Pre-cargados

La aplicación incluye un ejemplo completo de **María González** con:
- 4 asignaturas (Cálculo I, Física I, Programación I, Inglés I)
- Múltiples notas por asignatura
- Resultados esperados:
  - Promedio: 3.85 (Aceptable)
  - Estado: Advertencia (1 reprobada de 4)
  - Mejor asignatura: Inglés I (4.65)
  - Peor asignatura: Programación I (2.91)

## Tests Incluidos

El proyecto incluye **24 tests** que verifican:
- Creación de estudiantes
- Validaciones de entrada
- Agregar asignaturas y notas
- Cálculo de promedios
- Clasificación de rendimiento
- Estado académico
- Búsqueda de mejor/peor asignatura
- Caso completo de María González

## Interfaces Disponibles

### 1. CLI (Línea de Comandos)
- Menú interactivo
- Ideal para testing rápido
- Ejecución en terminal

### 2. GUI (JavaSwing)
- Interfaz gráfica con pestañas
- Más amigable para el usuario
- 5 pestañas:
  1. Estudiante
  2. Asignaturas
  3. Notas
  4. Reportes
  5. Ayuda

## DevContainer

El proyecto incluye configuración de DevContainer para:
- Java 21
- Maven
- Extensiones de VS Code para Java
- Entorno consistente y reproducible

## Autograding (GitHub Classroom)

El proyecto está configurado para autograding automático:
- Compilación: 10 puntos
- Tests unitarios: 90 puntos
- Total: 100 puntos

## Reglas del Negocio

### Estado de Aprobación
- **Aprobada con Excelencia**: Nota ≥ 4.5
- **Aprobada**: Nota entre 3.0 y 4.49
- **Reprobada**: Nota < 3.0

### Clasificación de Rendimiento
- **Excelente**: Promedio ≥ 4.5
- **Bueno**: Promedio ≥ 4.0
- **Aceptable**: Promedio ≥ 3.5
- **Regular**: Promedio ≥ 3.0
- **Deficiente**: Promedio < 3.0

### Estado Académico
- **Regular**: 0 reprobadas
- **Advertencia**: 1 a mitad de las materias reprobadas
- **Prueba Académica**: Más de la mitad reprobadas

## Solución de Problemas

### Error de compilación
```bash
mvn clean compile
```

### Tests fallan
```bash
mvn clean test
```

### No encuentra la clase principal
Asegúrate de usar el nombre completo:
```bash
mvn exec:java -Dexec.mainClass="edu.eam.ingesoft.estudiantes.ui.SistemaAcademicoCLI"
```

## Recursos Adicionales

- `README.md` - Documentación general del proyecto
- `enunciado.md` - Enunciado completo del ejercicio
- Tests en `src/test/java/com/eam/logica/EstudianteTest.java`

## Contacto

Para dudas o problemas, crear un issue en GitHub o consultar con el profesor.
