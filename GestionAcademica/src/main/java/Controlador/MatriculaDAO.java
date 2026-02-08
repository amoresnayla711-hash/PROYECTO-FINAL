/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Matricula;
import Excepciones.DatabaseException;
import Excepciones.ValidacionException;
import Modelo.Asignatura;
import javax.swing.JOptionPane;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;
import java.util.ArrayList;
import java.util.List;
import com.mongodb.client.model.Filters;
/**
 *
 * @author USER
 */
public class MatriculaDAO implements DAO<Matricula> {
    private MongoCollection<Document> coleccion;

    public MatriculaDAO() throws DatabaseException {
        MongoDatabase db = ConexionMongo.getDatabase();
        coleccion = db.getCollection("Matricula");
    }

    @Override
    public void insertar(Matricula matricula) throws DatabaseException, ValidacionException {
        try {
            if (matricula.getNombreEstudiante() == null || matricula.getNombreEstudiante().trim().isEmpty()) {
                throw new ValidacionException("El nombre del estudiante es obligatorio");
            }
            if (matricula.getMateria() == null || matricula.getMateria().trim().isEmpty()) {
                throw new ValidacionException("La materia es obligatoria");
            }
            if (matricula.getNrc() == null || matricula.getNrc().trim().isEmpty()) {
                throw new ValidacionException("El NRC es obligatorio");
            }
            Document filtroExistencia = new Document("nombreEstudiante", matricula.getNombreEstudiante())
                    .append("materia", matricula.getMateria())
                    .append("nrc", matricula.getNrc());
            
            if (coleccion.find(filtroExistencia).first() != null) {
                throw new ValidacionException("El estudiante ya está matriculado en esta materia con este NRC");
            }
            
            Document doc = new Document("nombreEstudiante", matricula.getNombreEstudiante())
                    .append("materia", matricula.getMateria())
                    .append("nrc", matricula.getNrc())
                    .append("fechaMatricula", new java.util.Date());
            
            coleccion.insertOne(doc);
        } catch (ValidacionException e) {
            throw e;
        } catch (Exception e) {
            throw new DatabaseException("Error al insertar matrícula: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Matricula> listar() throws DatabaseException {
        List<Matricula> lista = new ArrayList<>();
        try {
            for (Document doc : coleccion.find()) {
                Matricula matricula = new Matricula(
                    doc.getString("nombreEstudiante"),
                    doc.getString("materia"),
                    doc.getString("nrc")
                );
                lista.add(matricula);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al listar matrículas: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Matricula matricula) throws DatabaseException, ValidacionException {
        try {
            throw new DatabaseException("La actualización de matrículas no está soportada en esta versión. " +
                                      "Elimine y vuelva a crear la matrícula.");
        } catch (Exception e) {
            throw new DatabaseException("Error al actualizar matrícula: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String id) throws DatabaseException {
        try {
            Document filtro = new Document("_id", new ObjectId(id));
            long resultado = coleccion.deleteOne(filtro).getDeletedCount();
            if (resultado == 0) {
                throw new DatabaseException("No se encontró la matrícula con ID: " + id);
            }
        } catch (Exception e) {
            throw new DatabaseException("Error al eliminar matrícula: " + e.getMessage(), e);
        }
    }
    public void eliminarPorEstudianteMateriaNrc(String nombreEstudiante, String materia, String nrc) throws DatabaseException {
        try {
            Document filtro = new Document("nombreEstudiante", nombreEstudiante)
                    .append("materia", materia)
                    .append("nrc", nrc);
            long resultado = coleccion.deleteMany(filtro).getDeletedCount();
            if (resultado == 0) {
                throw new DatabaseException("No se encontró la matrícula para eliminar");
            }
        } catch (Exception e) {
            throw new DatabaseException("Error al eliminar matrícula: " + e.getMessage(), e);
        }
    }
    public void eliminarPorNrc(String nrc) throws DatabaseException {
        try {
            Document filtro = new Document("nrc", nrc);
            long resultado = coleccion.deleteMany(filtro).getDeletedCount();
            if (resultado == 0) {
                throw new DatabaseException("No se encontraron matrículas con NRC: " + nrc);
            }
        } catch (Exception e) {
            throw new DatabaseException("Error al eliminar matrículas por NRC: " + e.getMessage(), e);
        }
    }

    @Override
    public Matricula buscarPorId(String id) throws DatabaseException {
        try {
            Document doc = coleccion.find(new Document("_id", new ObjectId(id))).first();
            if (doc != null) {
                Matricula matricula = new Matricula(
                    doc.getString("nombreEstudiante"),
                    doc.getString("materia"),
                    doc.getString("nrc")
                );
                return matricula;
            }
            return null;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar matrícula: " + e.getMessage(), e);
        }
    }
    
    public List<Matricula> buscarPorEstudiante(String nombreEstudiante) throws DatabaseException {
        List<Matricula> lista = new ArrayList<>();
        try {
            for (Document doc : coleccion.find(new Document("nombreEstudiante", nombreEstudiante))) {
                Matricula matricula = new Matricula(
                    doc.getString("nombreEstudiante"),
                    doc.getString("materia"),
                    doc.getString("nrc")
                );
                lista.add(matricula);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar matrículas por estudiante: " + e.getMessage(), e);
        }
    }
    
    public List<Matricula> buscarPorAsignatura(String nrc) throws DatabaseException {
        List<Matricula> lista = new ArrayList<>();
        try {
            for (Document doc : coleccion.find(new Document("nrc", nrc))) {
                Matricula matricula = new Matricula(
                    doc.getString("nombreEstudiante"),
                    doc.getString("materia"),
                    doc.getString("nrc")
                );
                lista.add(matricula);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar matrículas por asignatura: " + e.getMessage(), e);
        }
    }
    
    public List<Matricula> buscarPorMateria(String materia) throws DatabaseException {
        List<Matricula> lista = new ArrayList<>();
        try {
            for (Document doc : coleccion.find(new Document("materia", materia))) {
                Matricula matricula = new Matricula(
                    doc.getString("nombreEstudiante"),
                    doc.getString("materia"),
                    doc.getString("nrc")
                );
                lista.add(matricula);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar matrículas por materia: " + e.getMessage(), e);
        }
    }
    
    public List<Matricula> buscarPorEstudianteYMateria(String nombreEstudiante, String materia) throws DatabaseException {
        List<Matricula> lista = new ArrayList<>();
        try {
            Document filtro = new Document("nombreEstudiante", nombreEstudiante)
                .append("materia", materia);
            
            for (Document doc : coleccion.find(filtro)) {
                Matricula matricula = new Matricula(
                    doc.getString("nombreEstudiante"),
                    doc.getString("materia"),
                    doc.getString("nrc")
                );
                lista.add(matricula);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar matrículas por estudiante y materia: " + e.getMessage(), e);
        }
    }
    
    public List<Matricula> buscarPorEstudianteYAsignatura(String nombreEstudiante, String nrc) throws DatabaseException {
        List<Matricula> lista = new ArrayList<>();
        try {
            Document filtro = new Document("nombreEstudiante", nombreEstudiante)
                .append("nrc", nrc);
            
            for (Document doc : coleccion.find(filtro)) {
                Matricula matricula = new Matricula(
                    doc.getString("nombreEstudiante"),
                    doc.getString("materia"),
                    doc.getString("nrc")
                );
                lista.add(matricula);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar matrículas por estudiante y NRC: " + e.getMessage(), e);
        }
    }
    
   public List<String> obtenerNombresEstudiantesPorAsignatura(String nombreAsignatura) throws DatabaseException {
    List<String> estudiantes = new ArrayList<>();
    try {
        if (nombreAsignatura == null || nombreAsignatura.trim().isEmpty()) {
            return estudiantes;
        }
        
        String nombreLimpio = nombreAsignatura.trim();
        
        // Buscar en la colección Matricula usando "materia"
        Document filtro = new Document("materia", 
            new Document("$regex", ".*" + nombreLimpio + ".*").append("$options", "i"));
        
        for (Document doc : coleccion.find(filtro)) {
            String nombreEstudiante = doc.getString("nombreEstudiante");
            if (nombreEstudiante != null && !nombreEstudiante.trim().isEmpty()) {
                String estudianteLimpio = nombreEstudiante.trim();
                if (!estudiantes.contains(estudianteLimpio)) {
                    estudiantes.add(estudianteLimpio);
                }
            }
        }
        if (estudiantes.isEmpty()) {
            Document filtroExacto = new Document("materia", nombreLimpio);
            for (Document doc : coleccion.find(filtroExacto)) {
                String nombreEstudiante = doc.getString("nombreEstudiante");
                if (nombreEstudiante != null && !nombreEstudiante.trim().isEmpty()) {
                    String estudianteLimpio = nombreEstudiante.trim();
                    if (!estudiantes.contains(estudianteLimpio)) {
                        estudiantes.add(estudianteLimpio);
                    }
                }
            }
        }
        
        return estudiantes;
    } catch (Exception e) {
        throw new DatabaseException("Error al obtener estudiantes por asignatura: " + e.getMessage(), e);
    }
}
    
    public List<String> obtenerNombresEstudiantesPorMateria(String materia) throws DatabaseException {
        List<String> estudiantes = new ArrayList<>();
        try {
            List<Matricula> matriculas = buscarPorMateria(materia);
            for (Matricula matricula : matriculas) {
                if (!estudiantes.contains(matricula.getNombreEstudiante())) {
                    estudiantes.add(matricula.getNombreEstudiante());
                }
            }
            return estudiantes;
        } catch (Exception e) {
            throw new DatabaseException("Error al obtener estudiantes por materia: " + e.getMessage(), e);
        }
    }
    
    public int contarMatriculasPorAsignatura(String nrc) throws DatabaseException {
        try {
            long count = coleccion.countDocuments(new Document("nrc", nrc));
            return (int) count;
        } catch (Exception e) {
            throw new DatabaseException("Error al contar matrículas por asignatura: " + e.getMessage(), e);
        }
    }
    
    public int contarMatriculasPorEstudiante(String nombreEstudiante) throws DatabaseException {
        try {
            long count = coleccion.countDocuments(new Document("nombreEstudiante", nombreEstudiante));
            return (int) count;
        } catch (Exception e) {
            throw new DatabaseException("Error al contar matrículas por estudiante: " + e.getMessage(), e);
        }
    }
    
    public boolean existeMatricula(String nombreEstudiante, String materia, String nrc) throws DatabaseException {
        try {
            Document filtro = new Document("nombreEstudiante", nombreEstudiante)
                    .append("materia", materia)
                    .append("nrc", nrc);
            Document resultado = coleccion.find(filtro).first();
            return resultado != null;
        } catch (Exception e) {
            throw new DatabaseException("Error al verificar existencia de matrícula: " + e.getMessage(), e);
        }
    }
    
    public void mostrarMatriculasParaDepuracion() throws DatabaseException {
    try {
        System.out.println("=== MATRÍCULAS EN BASE DE DATOS ===");
        int i = 1;
        for (Document doc : coleccion.find()) {
            System.out.println(i + ". Estudiante: '" + doc.getString("nombreEstudiante") + 
                             "', Materia: '" + doc.getString("materia") + 
                             "', NRC: '" + doc.getString("nrc") + "'");
            i++;
        }
        System.out.println("==================================");
    } catch (Exception e) {
        throw new DatabaseException("Error en depuración: " + e.getMessage(), e);
    }
}
    
    public void eliminarPorEstudiante(String nombreEstudiante) throws DatabaseException {
    try {
        String estudianteLimpio = nombreEstudiante.trim();
        Document filtro = new Document("nombreEstudiante", estudianteLimpio);
        
        long resultado = coleccion.deleteMany(filtro).getDeletedCount();
        System.out.println("Matrículas eliminadas para " + estudianteLimpio + ": " + resultado);
        
        if (resultado == 0) {
            throw new DatabaseException("No se encontraron matrículas para: " + estudianteLimpio);
        }
    } catch (Exception e) {
        throw new DatabaseException("Error al eliminar: " + e.getMessage(), e);
    }
}
    
}