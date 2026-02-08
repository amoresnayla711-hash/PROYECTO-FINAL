/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.*;
import Excepciones.DatabaseException;
import Excepciones.ValidacionException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import org.bson.Document;
/**
 *
 * @author USER
 */
public class ControladorPrincipal {
    private static ControladorPrincipal instancia;
    private DocenteDAO docenteDAO;
    private EstudianteDAO estudianteDAO;
    private AsignaturaDAO asignaturaDAO;
    private MatriculaDAO matriculaDAO;

    private ControladorPrincipal() throws DatabaseException {
        try {
            docenteDAO = new DocenteDAO();
            estudianteDAO = new EstudianteDAO();
            asignaturaDAO = new AsignaturaDAO();
            matriculaDAO = new MatriculaDAO();
        } catch (DatabaseException e) {
            throw new DatabaseException("Error al inicializar controladores: " + e.getMessage(), e);
        }
    }

    public static ControladorPrincipal getInstancia() throws DatabaseException {
        if (instancia == null) {
            instancia = new ControladorPrincipal();
        }
        return instancia;
    }

    // MÉTODOS PARA DOCENTES
    public void registrarDocente(String ci, String nombre, int edad, String departamento) {
        try {
            if (ci == null || ci.trim().isEmpty()) {
                throw new ValidacionException("El CI es obligatorio");
            }
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new ValidacionException("El nombre es obligatorio");
            }
            if (edad < 18 || edad > 100) {
                throw new ValidacionException("La edad debe estar entre 18 y 100 años");
            }
            if (departamento == null || departamento.trim().isEmpty()) {
                throw new ValidacionException("El departamento es obligatorio");
            }
            
            Docente docente = new Docente(ci, nombre, edad, departamento);
            docenteDAO.insertar(docente);
            JOptionPane.showMessageDialog(null, "Docente registrado exitosamente");
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, "Error de validación: " + e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error de base de datos: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizarDocente(String id, String ci, String nombre, int edad, String departamento) {
        try {
            if (id == null || id.trim().isEmpty()) {
                throw new ValidacionException("Seleccione un docente para actualizar");
            }
            
            Docente docente = new Docente(ci, nombre, edad, departamento);
            docente.setId(id);
            docenteDAO.actualizar(docente);
            JOptionPane.showMessageDialog(null, "Docente actualizado exitosamente");
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, "Error de validación: " + e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error de base de datos: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void eliminarDocente(String id) {
        try {
            if (id == null || id.trim().isEmpty()) {
                throw new ValidacionException("Seleccione un docente para eliminar");
            }
            
            int confirmacion = JOptionPane.showConfirmDialog(null, 
                "¿Está seguro de eliminar este docente?", 
                "Confirmar Eliminación", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                docenteDAO.eliminar(id);
                JOptionPane.showMessageDialog(null, "Docente eliminado exitosamente");
            }
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void cargarDocentesEnTabla(JTable tabla) {
        try {
            DefaultTableModel model = (DefaultTableModel) tabla.getModel();
            model.setRowCount(0);
            
            List<Docente> docentes = docenteDAO.listar();
            for (Docente d : docentes) {
                model.addRow(new Object[]{
                    d.getId(),
                    d.getCi(),
                    d.getNombre(),
                    d.getDepartamento(),
                    d.getEdad()
                });
            }
            
            if (docentes.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay docentes registrados", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar docentes: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //MÉTODOS PARA ESTUDIANTES 
    public void registrarEstudiante(String ci, String nombre, int edad, String carrera, String semestre, double pga) {
        try {
            if (ci == null || ci.trim().isEmpty()) {
                throw new ValidacionException("El CI es obligatorio");
            }
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new ValidacionException("El nombre es obligatorio");
            }
            if (edad < 16 || edad > 80) {
                throw new ValidacionException("La edad debe estar entre 16 y 80 años");
            }
            if (carrera == null || carrera.trim().isEmpty()) {
                throw new ValidacionException("La carrera es obligatoria");
            }
            if (semestre == null || semestre.trim().isEmpty()) {
                throw new ValidacionException("El semestre es obligatorio");
            }
            if (pga < 0 || pga > 20) {
                throw new ValidacionException("El PGA debe estar entre 0 y 20");
            }
            
            Estudiante estudiante = new Estudiante(ci, nombre, edad, carrera, semestre, pga);
            estudianteDAO.insertar(estudiante);
            JOptionPane.showMessageDialog(null, "Estudiante registrado exitosamente");
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, "Error de validación: " + e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error de base de datos: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizarEstudiante(String id, String ci, String nombre, int edad, String carrera, String semestre, double pga) {
        try {
            if (id == null || id.trim().isEmpty()) {
                throw new ValidacionException("Seleccione un estudiante para actualizar");
            }
            
            Estudiante estudiante = new Estudiante(ci, nombre, edad, carrera, semestre, pga);
            estudiante.setId(id);
            estudianteDAO.actualizar(estudiante);
            JOptionPane.showMessageDialog(null, "Estudiante actualizado exitosamente");
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, "Error de validación: " + e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error de base de datos: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void eliminarEstudiante(String id) {
        try {
            if (id == null || id.trim().isEmpty()) {
                throw new ValidacionException("Seleccione un estudiante para eliminar");
            }
            
            int confirmacion = JOptionPane.showConfirmDialog(null, 
                "¿Está seguro de eliminar este estudiante?", 
                "Confirmar Eliminación", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                estudianteDAO.eliminar(id);
                JOptionPane.showMessageDialog(null, "Estudiante eliminado exitosamente");
            }
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void cargarEstudiantesEnTabla(JTable tabla) {
        try {
            DefaultTableModel model = (DefaultTableModel) tabla.getModel();
            model.setRowCount(0);
            
            List<Estudiante> estudiantes = estudianteDAO.listar();
            for (Estudiante e : estudiantes) {
                model.addRow(new Object[]{
                    e.getId(),
                    e.getCi(),
                    e.getNombre(),
                    e.getCarrera(),
                    e.getEdad(),
                    e.getSemestre(),
                    String.format("%.2f", e.getPga())
                });
            }
            
            if (estudiantes.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay estudiantes registrados", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar estudiantes: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MÉTODOS PARA ASIGNATURAS 
    public void asignarAsignatura(String nombre, String nrc, String nombreDocente) {
        try {
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new ValidacionException("El nombre de la asignatura es obligatorio");
            }
            if (nrc == null || nrc.trim().isEmpty()) {
                throw new ValidacionException("El NRC es obligatorio");
            }
            if (nombreDocente == null || nombreDocente.trim().isEmpty()) {
                throw new ValidacionException("El nombre del docente es obligatorio");
            }
            Docente docente = docenteDAO.buscarPorNombre(nombreDocente);
            if (docente == null) {
                JOptionPane.showMessageDialog(null, "Docente no encontrado: " + nombreDocente, "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }           
            String idDocente = docente.getId();
            Asignatura asignatura = new Asignatura(nombre, nrc, nombreDocente);
            asignaturaDAO.insertar(asignatura);
            JOptionPane.showMessageDialog(null, "Asignatura asignada exitosamente");
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, "Error de validación: " + e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void eliminarAsignatura(String nrc) {
        try {
            if (nrc == null || nrc.trim().isEmpty()) {
                throw new ValidacionException("Seleccione una asignatura para eliminar");
            }
            
            int confirmacion = JOptionPane.showConfirmDialog(null, 
                "¿Está seguro de eliminar esta asignatura?", 
                "Confirmar Eliminación", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                asignaturaDAO.eliminarPorNrc(nrc);
                JOptionPane.showMessageDialog(null, "Asignatura eliminada exitosamente");
            }
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void cargarAsignaturasEnTabla(JTable tabla) {
        try {
            DefaultTableModel model = (DefaultTableModel) tabla.getModel();
            model.setRowCount(0);
            
            List<Asignatura> asignaturas = asignaturaDAO.listar();
            for (Asignatura a : asignaturas) {
                model.addRow(new Object[]{
                    a.getNombreDocente(),
                    a.getNombre(),
                    a.getNrc()
                });
            }
            
            if (asignaturas.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay asignaturas registradas", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar asignaturas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MÉTODOS PARA MATRÍCULAS
    public void matricularEstudiante(String nombreEstudiante, String materia, String nrc) {
        try {
            if (nombreEstudiante == null || nombreEstudiante.trim().isEmpty()) {
                throw new ValidacionException("El nombre del estudiante es obligatorio");
            }
            if (materia == null || materia.trim().isEmpty()) {
                throw new ValidacionException("La materia es obligatoria");
            }
            if (nrc == null || nrc.trim().isEmpty()) {
                throw new ValidacionException("El NRC es obligatorio");
            }
            Estudiante estudiante = estudianteDAO.buscarPorNombre(nombreEstudiante);
            if (estudiante == null) {
                JOptionPane.showMessageDialog(null, "Estudiante no encontrado: " + nombreEstudiante, "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Asignatura asignatura = asignaturaDAO.buscarPorNrc(nrc);
            if (asignatura == null) {
                JOptionPane.showMessageDialog(null, "Asignatura no encontrada con NRC: " + nrc, "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (matriculaDAO.existeMatricula(nombreEstudiante, materia, nrc)) {
                JOptionPane.showMessageDialog(null, 
                    "El estudiante ya está matriculado en esta materia con este NRC", 
                    "Advertencia", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Matricula matricula = new Matricula(nombreEstudiante, materia, nrc);
            matriculaDAO.insertar(matricula);
            JOptionPane.showMessageDialog(null, "Estudiante matriculado exitosamente");
        } catch (DatabaseException | ValidacionException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
public void eliminarMatricula(String nombreEstudiante) throws ValidacionException {
    try {
        if (nombreEstudiante == null || nombreEstudiante.trim().isEmpty()) {
            throw new ValidacionException("Seleccione una matrícula para eliminar");
        }
        matriculaDAO.eliminarPorEstudiante(nombreEstudiante);
    } catch (DatabaseException e) {
        throw new ValidacionException("Error: " + e.getMessage());
    }
}
    
    public void cargarMatriculasEnTabla(JTable tabla) {
        try {
            DefaultTableModel model = (DefaultTableModel) tabla.getModel();
            model.setRowCount(0);
            
            List<Matricula> matriculas = matriculaDAO.listar();
            for (Matricula m : matriculas) {
                model.addRow(new Object[]{
                    m.getNombreEstudiante(),
                    m.getMateria(),
                    m.getNrc()
                });
            }
            
            if (matriculas.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay matrículas registradas", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar matrículas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MÉTODOS PARA HISTORIAL ACADÉMICO 
    public void buscarHistorialAcademico(String nombreEstudiante, JTable tabla) {
        try {
            DefaultTableModel model = (DefaultTableModel) tabla.getModel();
            model.setRowCount(0);
            
            if (nombreEstudiante == null || nombreEstudiante.trim().isEmpty()) {
                throw new ValidacionException("Ingrese el nombre del estudiante para buscar");
            }
            
            Estudiante estudiante = estudianteDAO.buscarPorNombre(nombreEstudiante);
            if (estudiante != null) {
                model.addRow(new Object[]{
                    estudiante.getNombre(),
                    estudiante.getCarrera(),
                    estudiante.getSemestre(),
                    String.format("%.2f", estudiante.getPga())
                });
                List<Matricula> matriculas = matriculaDAO.buscarPorEstudiante(nombreEstudiante);
                if (!matriculas.isEmpty()) {
                    JOptionPane.showMessageDialog(null, 
                        "El estudiante está matriculado en " + matriculas.size() + " materias", 
                        "Información", 
                        JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Estudiante no encontrado: " + nombreEstudiante, "Error", JOptionPane.WARNING_MESSAGE);
            }
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    // MÉTODOS PARA REPORTES 

    public void buscarEstudiantesPorAsignatura(String nombreAsignatura, JTable tabla) {
    try {
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        model.setRowCount(0);       
        if (nombreAsignatura == null || nombreAsignatura.trim().isEmpty()) {
            throw new ValidacionException("Ingrese el nombre de la asignatura para buscar");
        }
        
        String nombreLimpio = nombreAsignatura.trim();
        System.out.println("Buscando estudiantes para asignatura: '" + nombreLimpio + "'");
        List<String> estudiantes = matriculaDAO.obtenerNombresEstudiantesPorAsignatura(nombreLimpio);
        
        if (estudiantes.isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                "No hay estudiantes matriculados en: " + nombreLimpio + 
                "\nNota: Escriba el nombre EXACTO de la materia (ej: 'POO')", 
                "Información", 
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            for (String estudiante : estudiantes) {
                model.addRow(new Object[]{estudiante});
            }
            JOptionPane.showMessageDialog(null, 
                "Total de estudiantes en " + nombreLimpio + ": " + estudiantes.size(), 
                "Resultados", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    } catch (DatabaseException e) {
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    } catch (ValidacionException e) {
        JOptionPane.showMessageDialog(null, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
    }
}

    public void buscarAsignaturasPorDocente(String nombreDocente, JTable tabla) {
        try {
            DefaultTableModel model = (DefaultTableModel) tabla.getModel();
            model.setRowCount(0);
            
            if (nombreDocente == null || nombreDocente.trim().isEmpty()) {
                throw new ValidacionException("Ingrese el nombre del docente para buscar");
            }
            
            List<Asignatura> asignaturas = asignaturaDAO.buscarPorDocente(nombreDocente);
            if (asignaturas.isEmpty()) {
                JOptionPane.showMessageDialog(null, "El docente no tiene asignaturas asignadas", "Información", JOptionPane.INFORMATION_MESSAGE);
            } else {
                for (Asignatura asignatura : asignaturas) {
                    model.addRow(new Object[]{asignatura.getNombre()});
                }
                JOptionPane.showMessageDialog(null, 
                    "Total de asignaturas: " + asignaturas.size(), 
                    "Resultados", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        }
    }
  
    
}