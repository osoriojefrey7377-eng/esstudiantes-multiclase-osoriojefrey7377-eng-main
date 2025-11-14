[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/oN5_alKk)
[![Open in Codespaces](https://classroom.github.com/assets/launch-codespace-2972f46106e565e64193e422d61a12cf1da4916b45550586e14ef0a7c637dd04.svg)](https://classroom.github.com/open-in-codespaces?assignment_repo_id=21509269)
# Sistema de Gestión Académica de Estudiantes

![Java](https://img.shields.io/badge/Java-21-orange)
![Maven](https://img.shields.io/badge/Maven-3.9+-blue)
![JUnit](https://img.shields.io/badge/JUnit-5.10-green)

Sistema para administrar el rendimiento académico de estudiantes de la Universidad "Excelencia Académica". Permite registrar calificaciones, calcular promedios, identificar fortalezas y debilidades académicas, y determinar el estado de aprobación.

## Características

- **Gestión de Estudiantes**: Registro de información personal y académica
- **Gestión de Asignaturas**: Hasta 8 asignaturas por estudiante
- **Gestión de Notas**: Hasta 10 notas por asignatura con sistema de ponderación
- **Cálculos Automáticos**:
  - Nota final por asignatura (promedio ponderado)
  - Promedio general del estudiante
  - Clasificación de rendimiento académico
  - Estado académico (Regular, Advertencia, Prueba Académica)
- **Análisis Estadístico**: Mejor/peor asignatura y notas individuales
- **Interfaces Múltiples**: CLI y GUI (JavaSwing)

## Estructura del Proyecto

```
src/
├── main/
│   └── java/
│       └── com/
│           └── eam/
│               └── logica/
│                   ├── Nota.java              # Clase para notas individuales
│                   ├── Asignatura.java        # Clase para asignaturas
│                   ├── Estudiante.java        # Clase principal del estudiante
│                   ├── SistemaAcademicoCLI.java  # Interfaz de línea de comandos
│                   └── SistemaAcademicoGUI.java  # Interfaz gráfica
└── test/
    └── java/
        └── com/
            └── eam/
                └── logica/
                    └── EstudianteTest.java    # Tests unitarios
```

## Requisitos

- **Java 21** o superior
- **Maven 3.9** o superior
- (Opcional) **VS Code** con extensiones de Java

## Instalación y Uso

### Opción 1: Desarrollo Local

1. **Clonar el repositorio**:
   ```bash
   git clone <url-del-repositorio>
   cd starter_estudiantes
   ```

2. **Compilar el proyecto**:
   ```bash
   mvn clean compile
   ```

3. **Ejecutar tests**:
   ```bash
   mvn test
   ```

4. **Ejecutar la aplicación CLI**:
   ```bash
   mvn exec:java -Dexec.mainClass="edu.eam.ingesoft.estudiantes.ui.SistemaAcademicoCLI"
   ```

5. **Ejecutar la aplicación GUI**:
   ```bash
   mvn exec:java -Dexec.mainClass="edu.eam.ingesoft.estudiantes.ui.SistemaAcademicoGUI"
   ```

### Opción 2: Usando DevContainer (Recomendado)

1. Abrir el proyecto en **VS Code**
2. Instalar la extensión **Dev Containers**
3. Presionar `F1` y seleccionar **"Dev Containers: Reopen in Container"**
4. El entorno se configurará automáticamente con Java 21 y Maven

## Uso del Sistema

### Interfaz CLI

La interfaz de línea de comandos ofrece un menú interactivo:

```
1. Crear nuevo estudiante
2. Agregar asignatura al estudiante
3. Agregar nota a una asignatura
4. Mostrar reporte completo del estudiante
5. Mostrar detalle de una asignatura
6. Cargar ejemplo (María González)
0. Salir
```

### Interfaz GUI

La interfaz gráfica tiene 5 pestañas:

1. **Estudiante**: Crear estudiante o cargar ejemplo
2. **Asignaturas**: Agregar y ver asignaturas
3. **Notas**: Agregar notas a asignaturas específicas
4. **Reportes**: Ver reporte académico completo
5. **Ayuda**: Guía de uso del sistema

## Reglas del Negocio

### Notas
- Valor: 0.0 a 5.0
- Porcentaje: Debe sumar exactamente 100% por asignatura
- Máximo 10 notas por asignatura

### Asignaturas
- Máximo 8 asignaturas por estudiante
- Nota final = Σ(valor × porcentaje/100)

### Estado de Aprobación
- **Aprobada con Excelencia**: Nota final ≥ 4.5
- **Aprobada**: Nota final entre 3.0 y 4.49
- **Reprobada**: Nota final < 3.0

### Clasificación de Rendimiento
- **Excelente**: Promedio ≥ 4.5
- **Bueno**: Promedio entre 4.0 y 4.49
- **Aceptable**: Promedio entre 3.5 y 3.99
- **Regular**: Promedio entre 3.0 y 3.49
- **Deficiente**: Promedio < 3.0

### Estado Académico
- **Regular**: Sin materias reprobadas
- **Advertencia**: Reprobó entre 1 y la mitad de las materias
- **Prueba Académica**: Reprobó más de la mitad

## Ejemplo de Uso (Código)

```java
// Crear estudiante
Estudiante maria = new Estudiante("María González", "202315001", 2);

// Crear asignatura con notas
Asignatura calculo = new Asignatura("Cálculo I");
calculo.agregarNota(new Nota("Parcial 1", 3.2, 30));
calculo.agregarNota(new Nota("Parcial 2", 3.5, 30));
calculo.agregarNota(new Nota("Examen Final", 3.8, 40));

// Agregar asignatura al estudiante
maria.agregarAsignatura(calculo);

// Calcular nota final
double notaFinal = calculo.calcularNotaFinal(); // 3.53

// Ver reporte completo
System.out.println(maria.mostrarReporteCompleto());
```

## Tests

El proyecto incluye tests completos para la clase `Estudiante`:

```bash
mvn test
```

Los tests cubren:
- Creación de estudiantes y validaciones
- Agregar asignaturas y notas
- Cálculo de promedios
- Clasificación de rendimiento
- Estado académico
- Búsqueda de mejor/peor asignatura
- Caso completo del ejemplo de María González

## Autograding (GitHub Classroom)

El proyecto está configurado para autograding:

- **Compilación**: 10 puntos
- **Tests**: 90 puntos
- **Total**: 100 puntos

Los tests se ejecutan automáticamente con cada push a GitHub.

## Estructura de Datos

El proyecto utiliza **ArrayList** para almacenar:
- Notas en cada asignatura
- Asignaturas en cada estudiante

## Tecnologías Utilizadas

- **Java 21**: Lenguaje de programación
- **Maven**: Gestión de dependencias y build
- **JUnit 5**: Framework de testing
- **JavaSwing**: Interfaz gráfica
- **GitHub Actions**: CI/CD y autograding
- **Dev Containers**: Entorno de desarrollo consistente

## Contribuir

Este es un proyecto académico. Para contribuir:

1. Fork el repositorio
2. Crear una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -m 'Agregar nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Crear un Pull Request

## Licencia

Proyecto académico para la Universidad EAM - 2025

## Autor

Universidad EAM - Facultad de Ingeniería

## Soporte

Para preguntas o problemas, abrir un issue en el repositorio de GitHub.
