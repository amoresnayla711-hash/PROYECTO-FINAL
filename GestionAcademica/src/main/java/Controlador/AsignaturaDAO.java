/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Asignatura;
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
public class AsignaturaDAO implements DAO<Asignatura> {
    private MongoCollection<Document> coleccion;

    public AsignaturaDAO() throws DatabaseException {
        MongoDatabase db = ConexionMongo.getDatabase();
        coleccion = db.getCollection("Asignatura");
    }

    @Override
    public void insertar(Asignatura asignatura) throws DatabaseException, ValidacionException {
        try {
            // Validaciones
            if (asignatura.getNombre() == null || asignatura.getNombre().trim().isEmpty()) {
                throw new ValidacionException("El nombre de la asignatura es obligatorio");
            }
            if (asignatura.getNrc() == null || asignatura.getNrc().trim().isEmpty()) {
                throw new ValidacionException("El NRC es obligatorio");
            }
            if (asignatura.getNombreDocente() == null || asignatura.getNombreDocente().trim().isEmpty()) {
                throw new ValidacionException("El nombre del docente es obligatorio");
            }
            
            Document existe = coleccion.find(new Document("nrc", asignatura.getNrc())).first();
            if (existe != null) {
                throw new ValidacionException("Ya existe una asignatura con el NRC: " + asignatura.getNrc());
            }
            
            Document doc = new Document("nombre", asignatura.getNombre())
                    .append("nrc", asignatura.getNrc())
                    .append("nombreDocente", asignatura.getNombreDocente());
            coleccion.insertOne(doc);
        } catch (ValidacionException e) {
            throw e;
        } catch (Exception e) {
            throw new DatabaseException("Error al insertar asignatura: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Asignatura> listar() throws DatabaseException {
        List<Asignatura> lista = new ArrayList<>();
        try {
            for (Document doc : coleccion.find()) {
                Asignatura asignatura = new Asignatura(
                    doc.getString("nombre"),
                    doc.getString("nrc"),
                    doc.getString("nombreDocente")
                );
                asignatura.setId(doc.getObjectId("_id").toString());
                lista.add(asignatura);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al listar asignaturas: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Asignatura asignatura) throws DatabaseException, ValidacionException {
        try {
            if (asignatura.getId() == null || asignatura.getId().trim().isEmpty()) {
                throw new ValidacionException("El ID de la asignatura es obligatorio para actualizar");
            }
            
            Document filtro = new Document("_id", new ObjectId(asignatura.getId()));
            Document actualizacion = new Document("$set", 
                new Document("nombre", asignatura.getNombre())
                    .append("nrc", asignatura.getNrc())
                    .append("nombreDocente", asignatura.getNombreDocente()));
            
            long resultado = coleccion.updateOne(filtro, actualizacion).getModifiedCount();
            if (resultado == 0) {
                throw new DatabaseException("No se encontró la asignatura con ID: " + asignatura.getId());
            }
        } catch (Exception e) {
            throw new DatabaseException("Error al actualizar asignatura: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String id) throws DatabaseException {
        try {
            Document filtro = new Document("_id", new ObjectId(id));
            long resultado = coleccion.deleteOne(filtro).getDeletedCount();
            if (resultado == 0) {
                throw new DatabaseException("No se encontró la asignatura con ID: " + id);
            }
        } catch (Exception e) {
            throw new DatabaseException("Error al eliminar asignatura: " + e.getMessage(), e);
        }
    }

    @Override
    public Asignatura buscarPorId(String id) throws DatabaseException {
        try {
            Document doc = coleccion.find(new Document("_id", new ObjectId(id))).first();
            if (doc != null) {
                Asignatura asignatura = new Asignatura(
                    doc.getString("nombre"),
                    doc.getString("nrc"),
                    doc.getString("nombreDocente")
                );
                asignatura.setId(doc.getObjectId("_id").toString());
                return asignatura;
            }
            return null;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar asignatura: " + e.getMessage(), e);
        }
    }
    
    public Asignatura buscarPorNombre(String nombre) throws DatabaseException {
        try {
            Document doc = coleccion.find(new Document("nombre", nombre)).first();
            if (doc != null) {
                Asignatura asignatura = new Asignatura(
                    doc.getString("nombre"),
                    doc.getString("nrc"),
                    doc.getString("nombreDocente")
                );
                asignatura.setId(doc.getObjectId("_id").toString());
                return asignatura;
            }
            return null;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar asignatura por nombre: " + e.getMessage(), e);
        }
    }
    
    public List<Asignatura> buscarPorDocente(String nombreDocente) throws DatabaseException {
        List<Asignatura> lista = new ArrayList<>();
        try {
            for (Document doc : coleccion.find(new Document("nombreDocente", nombreDocente))) {
                Asignatura asignatura = new Asignatura(
                    doc.getString("nombre"),
                    doc.getString("nrc"),
                    doc.getString("nombreDocente")
                );
                asignatura.setId(doc.getObjectId("_id").toString());
                lista.add(asignatura);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar asignaturas por docente: " + e.getMessage(), e);
        }
    }
    
    public Asignatura buscarPorNrc(String nrc) throws DatabaseException {
        try {
            Document doc = coleccion.find(new Document("nrc", nrc)).first();
            if (doc != null) {
                Asignatura asignatura = new Asignatura(
                    doc.getString("nombre"),
                    doc.getString("nrc"),
                    doc.getString("nombreDocente")
                );
                asignatura.setId(doc.getObjectId("_id").toString());
                return asignatura;
            }
            return null;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar asignatura por NRC: " + e.getMessage(), e);
        }
    }
    
    // Nuevo método para eliminar por NRC
    public void eliminarPorNrc(String nrc) throws DatabaseException {
        try {
            Document filtro = new Document("nrc", nrc);
            long resultado = coleccion.deleteOne(filtro).getDeletedCount();
            if (resultado == 0) {
                throw new DatabaseException("No se encontró la asignatura con NRC: " + nrc);
            }
        } catch (Exception e) {
            throw new DatabaseException("Error al eliminar asignatura por NRC: " + e.getMessage(), e);
        }
    }
}