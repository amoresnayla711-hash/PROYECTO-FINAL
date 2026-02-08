/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Estudiante;
import Excepciones.DatabaseException;
import Excepciones.ValidacionException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author USER
 */
public class EstudianteDAO implements DAO<Estudiante> {
    private MongoCollection<Document> coleccion;

    public EstudianteDAO() throws DatabaseException {
        MongoDatabase db = ConexionMongo.getDatabase();
        coleccion = db.getCollection("Estudiantes");
    }

    @Override
    public void insertar(Estudiante estudiante) throws DatabaseException, ValidacionException {
        try {
            if (estudiante.getCi() == null || estudiante.getCi().isEmpty()) {
                throw new ValidacionException("El CI del estudiante es obligatorio");
            }
            if (estudiante.getPga() < 0 || estudiante.getPga() > 20) {
                throw new ValidacionException("El PGA debe estar entre 0 y 20");
            }
            
            Document doc = new Document("ci", estudiante.getCi())
                    .append("nombre", estudiante.getNombre())
                    .append("edad", estudiante.getEdad())
                    .append("carrera", estudiante.getCarrera())
                    .append("semestre", estudiante.getSemestre())
                    .append("pga", estudiante.getPga());
            coleccion.insertOne(doc);
        } catch (Exception e) {
            if (e instanceof ValidacionException) {
                throw (ValidacionException) e;
            }
            throw new DatabaseException("Error al insertar estudiante: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Estudiante> listar() throws DatabaseException {
        List<Estudiante> lista = new ArrayList<>();
        try {
            for (Document doc : coleccion.find()) {
                Estudiante estudiante = new Estudiante(
                    doc.getString("ci"),
                    doc.getString("nombre"),
                    doc.getInteger("edad"),
                    doc.getString("carrera"),
                    doc.getString("semestre"),
                    doc.getDouble("pga")
                );
                estudiante.setId(doc.getObjectId("_id").toString());
                lista.add(estudiante);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al listar estudiantes: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Estudiante estudiante) throws DatabaseException, ValidacionException {
        try {
            Document filtro = new Document("_id", new ObjectId(estudiante.getId()));
            Document actualizacion = new Document("$set", 
                new Document("ci", estudiante.getCi())
                    .append("nombre", estudiante.getNombre())
                    .append("edad", estudiante.getEdad())
                    .append("carrera", estudiante.getCarrera())
                    .append("semestre", estudiante.getSemestre())
                    .append("pga", estudiante.getPga()));
            coleccion.updateOne(filtro, actualizacion);
        } catch (Exception e) {
            throw new DatabaseException("Error al actualizar estudiante: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String id) throws DatabaseException {
        try {
            Document filtro = new Document("_id", new ObjectId(id));
            coleccion.deleteOne(filtro);
        } catch (Exception e) {
            throw new DatabaseException("Error al eliminar estudiante: " + e.getMessage(), e);
        }
    }

    @Override
    public Estudiante buscarPorId(String id) throws DatabaseException {
        try {
            Document doc = coleccion.find(new Document("_id", new ObjectId(id))).first();
            if (doc != null) {
                Estudiante estudiante = new Estudiante(
                    doc.getString("ci"),
                    doc.getString("nombre"),
                    doc.getInteger("edad"),
                    doc.getString("carrera"),
                    doc.getString("semestre"),
                    doc.getDouble("pga")
                );
                estudiante.setId(doc.getObjectId("_id").toString());
                return estudiante;
            }
            return null;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar estudiante: " + e.getMessage(), e);
        }
    }
    
    public Estudiante buscarPorNombre(String nombre) throws DatabaseException {
        try {
            Document doc = coleccion.find(new Document("nombre", nombre)).first();
            if (doc != null) {
                Estudiante estudiante = new Estudiante(
                    doc.getString("ci"),
                    doc.getString("nombre"),
                    doc.getInteger("edad"),
                    doc.getString("carrera"),
                    doc.getString("semestre"),
                    doc.getDouble("pga")
                );
                estudiante.setId(doc.getObjectId("_id").toString());
                return estudiante;
            }
            return null;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar estudiante por nombre: " + e.getMessage(), e);
        }
    }
    
    public List<Estudiante> buscarPorCarrera(String carrera) throws DatabaseException {
        List<Estudiante> lista = new ArrayList<>();
        try {
            for (Document doc : coleccion.find(new Document("carrera", carrera))) {
                Estudiante estudiante = new Estudiante(
                    doc.getString("ci"),
                    doc.getString("nombre"),
                    doc.getInteger("edad"),
                    doc.getString("carrera"),
                    doc.getString("semestre"),
                    doc.getDouble("pga")
                );
                estudiante.setId(doc.getObjectId("_id").toString());
                lista.add(estudiante);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar estudiantes por carrera: " + e.getMessage(), e);
        }
    }
}