/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Excepciones.ValidacionException;
import Vista.Ventana;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author USER
 */
public class ControladorVentana {
    private Ventana ventana;
    private ControladorPrincipal controlador;
    
    public ControladorVentana(Ventana ventana) {
        this.ventana = ventana;
        try {
            this.controlador = ControladorPrincipal.getInstancia();
            configurarEventos();
            cargarDatosIniciales();
            configurarValidacionesVisuales();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(ventana, 
                "Error al inicializar: " + e.getMessage(),
                "Error de Inicialización", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void configurarEventos() {
        // DOCENTES 
        ventana.btnregistrar.addActionListener(e -> registrarDocente());
        ventana.btneliminar.addActionListener(e -> eliminarDocente());
        ventana.btnactualizar.addActionListener(e -> actualizarDocente());
        ventana.btnlimpiar.addActionListener(e -> limpiarCamposDocente());

        // ESTUDIANTES 
        ventana.btnregistrare.addActionListener(e -> registrarEstudiante());
        ventana.btneliminare.addActionListener(e -> eliminarEstudiante());
        ventana.btnactualizare.addActionListener(e -> actualizarEstudiante());
        ventana.btnlimpiare.addActionListener(e -> limpiarCamposEstudiante());

        // ASIGNATURAS 
        ventana.btnasignar.addActionListener(e -> {
            try {
                asignarAsignatura();
            } catch (ValidacionException ex) {
                JOptionPane.showMessageDialog(ventana, 
                    ex.getMessage(), 
                    "Validación", 
                    JOptionPane.WARNING_MESSAGE);
            }
        });
        ventana.btneliminara.addActionListener(e -> eliminarAsignatura());
        ventana.btnactualizara.addActionListener(e -> actualizarAsignatura());
        ventana.btnlimpiara.addActionListener(e -> limpiarCamposAsignatura());

        // MATRICULACIÓN 
        ventana.btnmatricular.addActionListener(e -> matricularEstudiante());
        // MÉTODO CORREGIDO: eliminar matrícula
        ventana.btneliminarm.addActionListener(e -> eliminarMatricula());
        ventana.btnacualizarm.addActionListener(e -> actualizarMatricula());
        ventana.btnlimpiarm.addActionListener(e -> limpiarCamposMatricula());

        // HISTORIAL ACADÉMICO 
        ventana.btnbuscar.addActionListener(e -> buscarHistorial());
        ventana.btnlimpiarh.addActionListener(e -> limpiarCamposHistorial());

        // REPORTES 
        ventana.btnbuscarra.addActionListener(e -> buscarEstudiantesPorAsignatura());
        ventana.btnlimpiarra.addActionListener(e -> limpiarCamposReporteAsignatura());
        ventana.btnactualizarra.addActionListener(e -> actualizarReporteAsignatura());
        ventana.btnbuscarrd.addActionListener(e -> buscarAsignaturasPorDocente());
        ventana.btnlimpiarrd.addActionListener(e -> limpiarCamposReporteDocente());
        ventana.btnactuallizarrd.addActionListener(e -> actualizarReporteDocente());
        ventana.jpasignaturas.addChangeListener(e -> actualizarTablasSegunPestana());

        ventana.jTabbedPane1.addChangeListener(e -> {
            if (ventana.jTabbedPane1.getSelectedIndex() == 0) {
                controlador.cargarDocentesEnTabla(ventana.jTable1);
            } else {
                controlador.cargarEstudiantesEnTabla(ventana.jTable2);
            }
        });
    }

    private void configurarValidacionesVisuales() {
        cambiarColorCampo(ventana.txtcid);
        cambiarColorCampo(ventana.txtnombred);
        cambiarColorCampo(ventana.txtdepartamentod);
        cambiarColorCampo(ventana.txtedadd);
        
        cambiarColorCampo(ventana.txtcie);
        cambiarColorCampo(ventana.txtnombree);
        cambiarColorCampo(ventana.txtcarrerae);
        cambiarColorCampo(ventana.txtedade);
        cambiarColorCampo(ventana.txtsemestre);
        cambiarColorCampo(ventana.txtpga);
        
        cambiarColorCampo(ventana.txtasignatura);
        cambiarColorCampo(ventana.txtnrc);
        cambiarColorCampo(ventana.txtnombredocente);
        
        cambiarColorCampo(ventana.txtnombreestm);
        cambiarColorCampo(ventana.txtnrcm);
        cambiarColorCampo(ventana.txtmateriam);
        
        cambiarColorCampo(ventana.txtnombreh);
        cambiarColorCampo(ventana.txtasignaturar);
        cambiarColorCampo(ventana.txtdocenterd);
    }
    
    private void cambiarColorCampo(JTextField campo) {
        campo.addPropertyChangeListener("text", evt -> {
            if (campo.getText().trim().isEmpty()) {
                campo.setBackground(new java.awt.Color(255, 230, 230));
            } else {
                campo.setBackground(java.awt.Color.WHITE);
            }
        });
    }

    private void cargarDatosIniciales() {
        actualizarTablasSegunPestana();
    }

    private void actualizarTablasSegunPestana() {
        int pestanaPrincipal = ventana.jpasignaturas.getSelectedIndex();
        
        switch (pestanaPrincipal) {
            case 0: // REGISTRO
                int pestanaRegistro = ventana.jTabbedPane1.getSelectedIndex();
                if (pestanaRegistro == 0) {
                    controlador.cargarDocentesEnTabla(ventana.jTable1);
                } else {
                    controlador.cargarEstudiantesEnTabla(ventana.jTable2);
                }
                break;
            case 1: // ASIGNATURAS
                controlador.cargarAsignaturasEnTabla(ventana.jTable3);
                break;
            case 2: // MATRÍCULAS
                controlador.cargarMatriculasEnTabla(ventana.jTable4);
                break;
        }
    }

    // VALIDACIONES 
    private void validarCamposDocente() throws ValidacionException {
        String ci = ventana.txtcid.getText().trim();
        String nombre = ventana.txtnombred.getText().trim();
        String departamento = ventana.txtdepartamentod.getText().trim();
        String edadTexto = ventana.txtedadd.getText().trim();
        
        if (ci.isEmpty()) {
            throw new ValidacionException("El campo CI es obligatorio");
        }
        if (nombre.isEmpty()) {
            throw new ValidacionException("El campo Nombre es obligatorio");
        }
        if (departamento.isEmpty()) {
            throw new ValidacionException("El campo Departamento es obligatorio");
        }
        if (edadTexto.isEmpty()) {
            throw new ValidacionException("El campo Edad es obligatorio");
        }
        
        try {
            int edad = Integer.parseInt(edadTexto);
            if (edad <= 0 || edad > 100) {
                throw new ValidacionException("La edad debe ser un número válido (1-100)");
            }
        } catch (NumberFormatException e) {
            throw new ValidacionException("La edad debe ser un número válido");
        }
    }
    
    private void validarCamposEstudiante() throws ValidacionException {
        String ci = ventana.txtcie.getText().trim();
        String nombre = ventana.txtnombree.getText().trim();
        String carrera = ventana.txtcarrerae.getText().trim();
        String edadTexto = ventana.txtedade.getText().trim();
        String semestre = ventana.txtsemestre.getText().trim();
        String pgaTexto = ventana.txtpga.getText().trim();
        
        if (ci.isEmpty()) {
            throw new ValidacionException("El campo CI es obligatorio");
        }
        if (nombre.isEmpty()) {
            throw new ValidacionException("El campo Nombre es obligatorio");
        }
        if (carrera.isEmpty()) {
            throw new ValidacionException("El campo Carrera es obligatorio");
        }
        if (edadTexto.isEmpty()) {
            throw new ValidacionException("El campo Edad es obligatorio");
        }
        if (semestre.isEmpty()) {
            throw new ValidacionException("El campo Semestre es obligatorio");
        }
        if (pgaTexto.isEmpty()) {
            throw new ValidacionException("El campo PGA es obligatorio");
        }
        
        try {
            int edad = Integer.parseInt(edadTexto);
            if (edad <= 0 || edad > 120) {
                throw new ValidacionException("La edad debe ser un número válido (1-120)");
            }
        } catch (NumberFormatException e) {
            throw new ValidacionException("La edad debe ser un número válido");
        }
        
        try {
            double pga = Double.parseDouble(pgaTexto);
            if (pga < 0 || pga > 20) {
                throw new ValidacionException("El PGA debe estar entre 0 y 20");
            }
        } catch (NumberFormatException e) {
            throw new ValidacionException("El PGA debe ser un número válido");
        }
    }
    
    private void validarCamposAsignatura() throws ValidacionException {
        String nombre = ventana.txtasignatura.getText().trim();
        String nrc = ventana.txtnrc.getText().trim();
        String docente = ventana.txtnombredocente.getText().trim();
        
        if (nombre.isEmpty()) {
            throw new ValidacionException("El campo Nombre de Asignatura es obligatorio");
        }
        if (nrc.isEmpty()) {
            throw new ValidacionException("El campo NRC es obligatorio");
        }
        if (docente.isEmpty()) {
            throw new ValidacionException("El campo Nombre del Docente es obligatorio");
        }
    }
    
    private void validarCamposMatricula() throws ValidacionException {
        String nombreEstudiante = ventana.txtnombreestm.getText().trim();
        String materia = ventana.txtmateriam.getText().trim();
        String nrc = ventana.txtnrcm.getText().trim();
        
        if (nombreEstudiante.isEmpty()) {
            throw new ValidacionException("El campo Nombre del Estudiante es obligatorio");
        }
        if (materia.isEmpty()) {
            throw new ValidacionException("El campo Materia es obligatorio");
        }
        if (nrc.isEmpty()) {
            throw new ValidacionException("El campo NRC es obligatorio");
        }
    }

    // MÉTODOS DOCENTES 
    private void registrarDocente() {
        try {
            validarCamposDocente();
            
            String ci = ventana.txtcid.getText().trim();
            String nombre = ventana.txtnombred.getText().trim();
            String departamento = ventana.txtdepartamentod.getText().trim();
            int edad = Integer.parseInt(ventana.txtedadd.getText().trim());

            controlador.registrarDocente(ci, nombre, edad, departamento);
            controlador.cargarDocentesEnTabla(ventana.jTable1);
            limpiarCamposDocente();
            
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(ventana, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(ventana, "La edad debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(ventana, "Error al registrar docente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarDocente() {
        int fila = ventana.jTable1.getSelectedRow();
        if (fila >= 0) {
            String id = (String) ventana.jTable1.getValueAt(fila, 0);
            String nombre = (String) ventana.jTable1.getValueAt(fila, 2);
            
            int confirmacion = JOptionPane.showConfirmDialog(ventana, 
                "¿Está seguro de eliminar al docente: " + nombre + "?", 
                "Confirmar Eliminación", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                controlador.eliminarDocente(id);
                controlador.cargarDocentesEnTabla(ventana.jTable1);
                limpiarCamposDocente();
            }
        } else {
            JOptionPane.showMessageDialog(ventana, "Seleccione un docente de la tabla", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarDocente() {
        int fila = ventana.jTable1.getSelectedRow();
        if (fila >= 0) {
            try {
                validarCamposDocente();
                
                String id = (String) ventana.jTable1.getValueAt(fila, 0);
                String ci = ventana.txtcid.getText().trim();
                String nombre = ventana.txtnombred.getText().trim();
                String departamento = ventana.txtdepartamentod.getText().trim();
                int edad = Integer.parseInt(ventana.txtedadd.getText().trim());

                controlador.actualizarDocente(id, ci, nombre, edad, departamento);
                controlador.cargarDocentesEnTabla(ventana.jTable1);
                
            } catch (ValidacionException e) {
                JOptionPane.showMessageDialog(ventana, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(ventana, "La edad debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(ventana, "Error al actualizar docente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(ventana, "Seleccione un docente de la tabla", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limpiarCamposDocente() {
        ventana.txtidd.setText("");
        ventana.txtcid.setText("");
        ventana.txtnombred.setText("");
        ventana.txtdepartamentod.setText("");
        ventana.txtedadd.setText("");
    }

    // MÉTODOS ESTUDIANTES 
    private void registrarEstudiante() {
        try {
            validarCamposEstudiante();
            
            String ci = ventana.txtcie.getText().trim();
            String nombre = ventana.txtnombree.getText().trim();
            String carrera = ventana.txtcarrerae.getText().trim();
            int edad = Integer.parseInt(ventana.txtedade.getText().trim());
            String semestre = ventana.txtsemestre.getText().trim();
            double pga = Double.parseDouble(ventana.txtpga.getText().trim());

            controlador.registrarEstudiante(ci, nombre, edad, carrera, semestre, pga);
            controlador.cargarEstudiantesEnTabla(ventana.jTable2);
            limpiarCamposEstudiante();
            
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(ventana, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(ventana, "Edad y PGA deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(ventana, "Error al registrar estudiante: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarEstudiante() {
        int fila = ventana.jTable2.getSelectedRow();
        if (fila >= 0) {
            String id = (String) ventana.jTable2.getValueAt(fila, 0);
            String nombre = (String) ventana.jTable2.getValueAt(fila, 2);
            
            int confirmacion = JOptionPane.showConfirmDialog(ventana, 
                "¿Está seguro de eliminar al estudiante: " + nombre + "?", 
                "Confirmar Eliminación", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                controlador.eliminarEstudiante(id);
                controlador.cargarEstudiantesEnTabla(ventana.jTable2);
                limpiarCamposEstudiante();
            }
        } else {
            JOptionPane.showMessageDialog(ventana, "Seleccione un estudiante de la tabla", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarEstudiante() {
        int fila = ventana.jTable2.getSelectedRow();
        if (fila >= 0) {
            try {
                validarCamposEstudiante();
                
                String id = (String) ventana.jTable2.getValueAt(fila, 0);
                String ci = ventana.txtcie.getText().trim();
                String nombre = ventana.txtnombree.getText().trim();
                String carrera = ventana.txtcarrerae.getText().trim();
                int edad = Integer.parseInt(ventana.txtedade.getText().trim());
                String semestre = ventana.txtsemestre.getText().trim();
                double pga = Double.parseDouble(ventana.txtpga.getText().trim());

                controlador.actualizarEstudiante(id, ci, nombre, edad, carrera, semestre, pga);
                controlador.cargarEstudiantesEnTabla(ventana.jTable2);
                
            } catch (ValidacionException e) {
                JOptionPane.showMessageDialog(ventana, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(ventana, "Edad y PGA deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(ventana, "Error al actualizar estudiante: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(ventana, "Seleccione un estudiante de la tabla", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limpiarCamposEstudiante() {
        ventana.txtide.setText("");
        ventana.txtcie.setText("");
        ventana.txtnombree.setText("");
        ventana.txtcarrerae.setText("");
        ventana.txtedade.setText("");
        ventana.txtsemestre.setText("");
        ventana.txtpga.setText("");
    }

    // MÉTODOS ASIGNATURAS
    private void asignarAsignatura() throws ValidacionException {
        try {
            validarCamposAsignatura();
            
            String nombre = ventana.txtasignatura.getText().trim();
            String nrc = ventana.txtnrc.getText().trim();
            String docente = ventana.txtnombredocente.getText().trim();

            controlador.asignarAsignatura(nombre, nrc, docente);
            controlador.cargarAsignaturasEnTabla(ventana.jTable3);
            limpiarCamposAsignatura();
            
        } catch (ValidacionException e) {
            throw e;
        } catch (Exception e) {
            throw new ValidacionException("Error al asignar asignatura: " + e.getMessage());
        }
    }

    private void eliminarAsignatura() {
        int fila = ventana.jTable3.getSelectedRow();
        if (fila >= 0) {
            String nrc = (String) ventana.jTable3.getValueAt(fila, 2);
            String nombre = (String) ventana.jTable3.getValueAt(fila, 1);
            String docente = (String) ventana.jTable3.getValueAt(fila, 0);
            
            int confirmacion = JOptionPane.showConfirmDialog(ventana, 
                "¿Está seguro de eliminar la asignatura:\n" +
                "Docente: " + docente + "\n" +
                "Asignatura: " + nombre + "\n" +
                "NRC: " + nrc + "?", 
                "Confirmar Eliminación", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                controlador.eliminarAsignatura(nrc);
                controlador.cargarAsignaturasEnTabla(ventana.jTable3);
                limpiarCamposAsignatura();
            }
        } else {
            JOptionPane.showMessageDialog(ventana, "Seleccione una asignatura de la tabla", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarAsignatura() {
        JOptionPane.showMessageDialog(ventana, 
            "Función de actualizar asignatura en desarrollo\nPara modificar, elimine y cree una nueva asignatura", 
            "Información", 
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void limpiarCamposAsignatura() {
        ventana.txtasignatura.setText("");
        ventana.txtnrc.setText("");
        ventana.txtnombredocente.setText("");
    }

    // MÉTODOS MATRICULACIÓN 
    private void matricularEstudiante() {
        try {
            validarCamposMatricula();
            
            String nombre = ventana.txtnombreestm.getText().trim();
            String materia = ventana.txtmateriam.getText().trim();
            String nrc = ventana.txtnrcm.getText().trim();

            controlador.matricularEstudiante(nombre, materia, nrc);
            controlador.cargarMatriculasEnTabla(ventana.jTable4);
            limpiarCamposMatricula();
            
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(ventana, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(ventana, "Error al matricular estudiante: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarMatricula() {
    int fila = ventana.jTable4.getSelectedRow();
    if (fila >= 0) {
        try {
            Object estudianteObj = ventana.jTable4.getValueAt(fila, 0);
            
            if (estudianteObj == null) {
                JOptionPane.showMessageDialog(ventana, 
                    "Error: No se encontró el nombre del estudiante", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }           
            String nombreEstudiante = estudianteObj.toString().trim();
            int confirmacion = JOptionPane.showConfirmDialog(ventana, 
                "¿Eliminar TODAS las matrículas de: " + nombreEstudiante + "?", 
                "Confirmar", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                controlador.eliminarMatricula(nombreEstudiante);
                controlador.cargarMatriculasEnTabla(ventana.jTable4);
                JOptionPane.showMessageDialog(ventana, 
                    "Matrícula(s) eliminada(s) exitosamente", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(ventana, 
                "Error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    } else {
        JOptionPane.showMessageDialog(ventana, 
            "Seleccione una matrícula para eliminar", 
            "Advertencia", 
            JOptionPane.WARNING_MESSAGE);
    }
}

    private void actualizarMatricula() {
        JOptionPane.showMessageDialog(ventana, 
            "Función de actualizar matrícula en desarrollo\nPara modificar, elimine y cree una nueva matrícula", 
            "Información", 
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void limpiarCamposMatricula() {
        ventana.txtnombreestm.setText("");
        ventana.txtmateriam.setText("");
        ventana.txtnrcm.setText("");
    }

    // MÉTODOS HISTORIAL ACADÉMICO 
    private void buscarHistorial() {
        String nombre = ventana.txtnombreh.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, 
                "Ingrese el nombre del estudiante para buscar su historial", 
                "Campo requerido", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        controlador.buscarHistorialAcademico(nombre, ventana.jTable5);
    }

    private void limpiarCamposHistorial() {
        ventana.txtnombreh.setText("");
        DefaultTableModel model = (DefaultTableModel) ventana.jTable5.getModel();
        model.setRowCount(0);
    }

    // MÉTODOS REPORTES 
    private void buscarEstudiantesPorAsignatura() {
    String materia = ventana.txtasignaturar.getText().trim();
    if (materia.isEmpty()) {
        JOptionPane.showMessageDialog(ventana, 
            "Ingrese el NRC exacto de la materia para buscar\n" +
            "Ejemplo: 'POO', 'Matemáticas', 'Física'", 
            "Campo requerido", 
            JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    System.out.println("Buscando estudiantes para materia: '" + materia + "'");
    JOptionPane.showMessageDialog(ventana, 
        "Buscando estudiantes para la materia:\n" + materia + 
        "\n\nNota: El nombre debe coincidir EXACTAMENTE con el campo 'Materia' de las matrículas.", 
        "Búsqueda iniciada", 
        JOptionPane.INFORMATION_MESSAGE);
    
    controlador.buscarEstudiantesPorAsignatura(materia, ventana.jTable6);
}

    private void limpiarCamposReporteAsignatura() {
        ventana.txtasignaturar.setText("");
        DefaultTableModel model = (DefaultTableModel) ventana.jTable6.getModel();
        model.setRowCount(0);
    }

    private void actualizarReporteAsignatura() {
        buscarEstudiantesPorAsignatura();
    }

    private void buscarAsignaturasPorDocente() {
        String docente = ventana.txtdocenterd.getText().trim();
        if (docente.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, 
                "Ingrese el nombre del docente para buscar asignaturas", 
                "Campo requerido", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        controlador.buscarAsignaturasPorDocente(docente, ventana.jTable7);
    }

    private void limpiarCamposReporteDocente() {
        ventana.txtdocenterd.setText("");
        DefaultTableModel model = (DefaultTableModel) ventana.jTable7.getModel();
        model.setRowCount(0);
    }

    private void actualizarReporteDocente() {
        buscarAsignaturasPorDocente();
    }
}