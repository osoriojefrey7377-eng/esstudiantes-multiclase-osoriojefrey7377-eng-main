package edu.eam.ingesoft.estudiantes.ui;

import edu.eam.ingesoft.estudiantes.logica.Asignatura;
import edu.eam.ingesoft.estudiantes.logica.Estudiante;
import edu.eam.ingesoft.estudiantes.logica.Nota;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Interfaz Gráfica (GUI) para el Sistema de Gestión Académica usando JavaSwing.
 * Proporciona una interfaz visual con pestañas para gestionar estudiantes y asignaturas.
 */
public class SistemaAcademicoGUI extends JFrame {

    private Estudiante estudiante;

    // Componentes de la pestaña de Estudiante
    private JTextField txtNombre;
    private JTextField txtCodigo;
    private JTextField txtSemestre;
    private JLabel lblEstudianteInfo;

    // Componentes de la pestaña de Asignaturas
    private JTextField txtCodigoAsignatura;
    private JTextField txtNombreAsignatura;
    private JList<String> listaAsignaturas;
    private DefaultListModel<String> modeloLista;

    // Componentes de la pestaña de Notas
    private JComboBox<String> comboAsignaturas;
    private JTextField txtNombreNota;
    private JTextField txtValorNota;
    private JTextField txtPorcentajeNota;
    private JTextArea txtDetalleAsignatura;

    // Componentes de la pestaña de Reportes
    private JTextArea txtReporte;

    public SistemaAcademicoGUI() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Sistema de Gestión Académica - Universidad Excelencia Académica");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("📋 Estudiante", crearPanelEstudiante());
        tabbedPane.addTab("📚 Asignaturas", crearPanelAsignaturas());
        tabbedPane.addTab("📝 Notas", crearPanelNotas());
        tabbedPane.addTab("📊 Reportes", crearPanelReportes());
        tabbedPane.addTab("ℹ️ Ayuda", crearPanelAyuda());

        add(tabbedPane);
    }

    private JPanel crearPanelEstudiante() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Panel superior con título
        JLabel titulo = new JLabel("Crear Nuevo Estudiante", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        // Panel central con formulario
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Nombre completo
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Nombre completo:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtNombre = new JTextField(20);
        formPanel.add(txtNombre, gbc);

        // Código
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Código:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtCodigo = new JTextField(20);
        formPanel.add(txtCodigo, gbc);

        // Semestre
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Semestre:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtSemestre = new JTextField(20);
        formPanel.add(txtSemestre, gbc);

        // Botones
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 3;
        JPanel botonesPanel = new JPanel(new FlowLayout());
        JButton btnCrear = new JButton("Crear Estudiante");
        btnCrear.addActionListener(this::crearEstudiante);
        JButton btnEjemplo = new JButton("Cargar Ejemplo");
        btnEjemplo.addActionListener(this::cargarEjemplo);
        botonesPanel.add(btnCrear);
        botonesPanel.add(btnEjemplo);
        formPanel.add(botonesPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);

        // Panel inferior con información del estudiante
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBorder(BorderFactory.createTitledBorder("Información del Estudiante"));
        lblEstudianteInfo = new JLabel("No hay estudiante creado", SwingConstants.CENTER);
        lblEstudianteInfo.setFont(new Font("Monospaced", Font.PLAIN, 12));
        infoPanel.add(lblEstudianteInfo, BorderLayout.CENTER);
        panel.add(infoPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelAsignaturas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Panel superior
        JLabel titulo = new JLabel("Gestión de Asignaturas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        // Panel central
        JPanel centroPanel = new JPanel(new BorderLayout(10, 10));

        // Formulario para agregar asignatura
        JPanel formPanel = new JPanel(new FlowLayout());
        formPanel.add(new JLabel("Código:"));
        txtCodigoAsignatura = new JTextField(10);
        formPanel.add(txtCodigoAsignatura);
        formPanel.add(new JLabel("Nombre:"));
        txtNombreAsignatura = new JTextField(15);
        formPanel.add(txtNombreAsignatura);
        JButton btnAgregar = new JButton("Agregar Asignatura");
        btnAgregar.addActionListener(this::agregarAsignatura);
        formPanel.add(btnAgregar);
        centroPanel.add(formPanel, BorderLayout.NORTH);

        // Lista de asignaturas
        modeloLista = new DefaultListModel<>();
        listaAsignaturas = new JList<>(modeloLista);
        JScrollPane scrollPane = new JScrollPane(listaAsignaturas);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Asignaturas Registradas (0/8)"));
        centroPanel.add(scrollPane, BorderLayout.CENTER);

        panel.add(centroPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelNotas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Panel superior
        JLabel titulo = new JLabel("Gestión de Notas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        // Panel central con formulario
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Seleccionar asignatura
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Asignatura:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        comboAsignaturas = new JComboBox<>();
        comboAsignaturas.addActionListener(this::actualizarDetalleAsignatura);
        formPanel.add(comboAsignaturas, gbc);

        // Nombre de la nota
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Nombre evaluación:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtNombreNota = new JTextField(20);
        formPanel.add(txtNombreNota, gbc);

        // Valor de la nota
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Valor (0.0 - 5.0):"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtValorNota = new JTextField(20);
        formPanel.add(txtValorNota, gbc);

        // Porcentaje
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Porcentaje (%):"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtPorcentajeNota = new JTextField(20);
        formPanel.add(txtPorcentajeNota, gbc);

        // Botón agregar
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        JButton btnAgregarNota = new JButton("Agregar Nota");
        btnAgregarNota.addActionListener(this::agregarNota);
        formPanel.add(btnAgregarNota, gbc);

        panel.add(formPanel, BorderLayout.NORTH);

        // Panel con detalle de asignatura
        JPanel detallePanel = new JPanel(new BorderLayout());
        detallePanel.setBorder(BorderFactory.createTitledBorder("Detalle de la Asignatura"));
        txtDetalleAsignatura = new JTextArea(10, 40);
        txtDetalleAsignatura.setEditable(false);
        txtDetalleAsignatura.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollDetalle = new JScrollPane(txtDetalleAsignatura);
        detallePanel.add(scrollDetalle, BorderLayout.CENTER);
        panel.add(detallePanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelReportes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Panel superior
        JLabel titulo = new JLabel("Reporte Académico Completo", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        // Área de texto para el reporte
        txtReporte = new JTextArea();
        txtReporte.setEditable(false);
        txtReporte.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtReporte);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Botón para generar reporte
        JButton btnGenerarReporte = new JButton("Generar Reporte");
        btnGenerarReporte.addActionListener(this::generarReporte);
        panel.add(btnGenerarReporte, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelAyuda() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Ayuda del Sistema", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JTextArea txtAyuda = new JTextArea();
        txtAyuda.setEditable(false);
        txtAyuda.setLineWrap(true);
        txtAyuda.setWrapStyleWord(true);
        txtAyuda.setFont(new Font("Arial", Font.PLAIN, 12));
        txtAyuda.setText("""
                GUÍA DE USO DEL SISTEMA DE GESTIÓN ACADÉMICA

                1. CREAR ESTUDIANTE
                   - Vaya a la pestaña "Estudiante"
                   - Ingrese el nombre completo, código y semestre
                   - Haga clic en "Crear Estudiante"
                   - O use "Cargar Ejemplo" para datos de prueba

                2. AGREGAR ASIGNATURAS
                   - Vaya a la pestaña "Asignaturas"
                   - Ingrese el nombre de la asignatura
                   - Haga clic en "Agregar Asignatura"
                   - Puede agregar hasta 8 asignaturas

                3. AGREGAR NOTAS
                   - Vaya a la pestaña "Notas"
                   - Seleccione la asignatura del menú desplegable
                   - Ingrese nombre, valor (0.0-5.0) y porcentaje de la nota
                   - Haga clic en "Agregar Nota"
                   - Los porcentajes deben sumar exactamente 100%

                4. VER REPORTES
                   - Vaya a la pestaña "Reportes"
                   - Haga clic en "Generar Reporte"
                   - Verá el reporte completo con:
                     * Información del estudiante
                     * Notas finales de cada asignatura
                     * Promedio general
                     * Estado académico
                     * Mejor y peor asignatura

                REGLAS IMPORTANTES:
                - Las notas deben estar entre 0.0 y 5.0
                - Los porcentajes de una asignatura deben sumar 100%
                - La nota mínima para aprobar es 3.0
                - Nota >= 4.5 es "Aprobada con Excelencia"
                - Máximo 10 notas por asignatura
                - Máximo 8 asignaturas por estudiante
                """);

        JScrollPane scrollPane = new JScrollPane(txtAyuda);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void crearEstudiante(ActionEvent e) {
        try {
            String nombre = txtNombre.getText().trim();
            String codigo = txtCodigo.getText().trim();
            int semestre = Integer.parseInt(txtSemestre.getText().trim());

            estudiante = new Estudiante(nombre, codigo, semestre);
            lblEstudianteInfo.setText(String.format(
                    "<html><b>Nombre:</b> %s<br><b>Código:</b> %s<br><b>Semestre:</b> %d</html>",
                    nombre, codigo, semestre));

            JOptionPane.showMessageDialog(this,
                    "Estudiante creado exitosamente!",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

            actualizarComboAsignaturas();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "El semestre debe ser un número válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarEjemplo(ActionEvent e) {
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

        lblEstudianteInfo.setText(
                "<html><b>Nombre:</b> María González<br><b>Código:</b> 202315001<br><b>Semestre:</b> 2</html>");

        actualizarListaAsignaturas();
        actualizarComboAsignaturas();

        JOptionPane.showMessageDialog(this,
                "Ejemplo de María González cargado exitosamente!\n4 asignaturas con sus notas.",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void agregarAsignatura(ActionEvent e) {
        if (estudiante == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe crear un estudiante primero.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String codigo = txtCodigoAsignatura.getText().trim();
        String nombre = txtNombreAsignatura.getText().trim();

        if (estudiante.agregarAsignatura(codigo, nombre)) {
            txtCodigoAsignatura.setText("");
            txtNombreAsignatura.setText("");
            actualizarListaAsignaturas();
            actualizarComboAsignaturas();
            JOptionPane.showMessageDialog(this,
                    "Asignatura agregada exitosamente!",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pueden agregar más asignaturas (límite: 8)",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void agregarNota(ActionEvent e) {
        if (estudiante == null || comboAsignaturas.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar una asignatura.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int indice = comboAsignaturas.getSelectedIndex();
            Asignatura asignatura = estudiante.getAsignaturas().get(indice);

            String nombre = txtNombreNota.getText().trim();
            double valor = Double.parseDouble(txtValorNota.getText().trim());
            double porcentaje = Double.parseDouble(txtPorcentajeNota.getText().trim());

            if (asignatura.agregarNota(nombre, valor, porcentaje)) {
                txtNombreNota.setText("");
                txtValorNota.setText("");
                txtPorcentajeNota.setText("");
                actualizarDetalleAsignatura(null);

                JOptionPane.showMessageDialog(this,
                        "Nota agregada exitosamente!",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pueden agregar más notas a esta asignatura (límite: 10)",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "El valor y porcentaje deben ser números válidos.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarDetalleAsignatura(ActionEvent e) {
        if (estudiante == null || comboAsignaturas.getSelectedIndex() < 0) {
            txtDetalleAsignatura.setText("Seleccione una asignatura");
            return;
        }

        int indice = comboAsignaturas.getSelectedIndex();
        Asignatura asignatura = estudiante.getAsignaturas().get(indice);
        txtDetalleAsignatura.setText(asignatura.mostrarDetalle());
    }

    private void generarReporte(ActionEvent e) {
        if (estudiante == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe crear un estudiante primero.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        txtReporte.setText(estudiante.mostrarReporteCompleto());
    }

    private void actualizarListaAsignaturas() {
        modeloLista.clear();
        if (estudiante != null) {
            for (Asignatura asig : estudiante.getAsignaturas()) {
                modeloLista.addElement(asig.getNombre() + " (" + asig.getCantidadNotas() + " notas)");
            }
        }
    }

    private void actualizarComboAsignaturas() {
        comboAsignaturas.removeAllItems();
        if (estudiante != null) {
            for (Asignatura asig : estudiante.getAsignaturas()) {
                comboAsignaturas.addItem(asig.getNombre());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SistemaAcademicoGUI gui = new SistemaAcademicoGUI();
            gui.setVisible(true);
        });
    }
}
