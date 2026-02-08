/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Docente;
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
public class DocenteDAO implements DAO<Docente> {
    private MongoCollection<Document> coleccion;

    public DocenteDAO() throws DatabaseException {
        MongoDatabase db = ConexionMongo.getDatabase();
        coleccion = db.getCollection("Docente");
    }

    @Override
    public void insertar(Docente docente) throws DatabaseException, ValidacionException {
        try {
            if (docente.getCi() == null || docente.getCi().trim().isEmpty()) {
                throw new ValidacionException("El CI del docente es obligatorio");
            }
            if (docente.getNombre() == null || docente.getNombre().trim().isEmpty()) {
                throw new ValidacionException("El nombre del docente es obligatorio");
            }
            if (docente.getDepartamento() == null || docente.getDepartamento().trim().isEmpty()) {
                throw new ValidacionException("El departamento es obligatorio");
            }
            if (docente.getEdad() <= 0 || docente.getEdad() > 120) {
                throw new ValidacionException("La edad debe estar entre 1 y 120 años");
            }
            Document existe = coleccion.find(new Document("ci", docente.getCi())).first();
            if (existe != null) {
                throw new ValidacionException("Ya existe un docente con el CI: " + docente.getCi());
            }
            
            Document doc = new Document("ci", docente.getCi())
                    .append("nombre", docente.getNombre())
                    .append("edad", docente.getEdad())
                    .append("departamento", docente.getDepartamento());
            coleccion.insertOne(doc);
        } catch (ValidacionException e) {
            throw e;
        } catch (Exception e) {
            throw new DatabaseException("Error al insertar docente: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Docente> listar() throws DatabaseException {
        List<Docente> lista = new ArrayList<>();
        try {
            for (Document doc : coleccion.find()) {
                Docente docente = new Docente(
                    doc.getString("ci"),
                    doc.getString("nombre"),
                    doc.getInteger("edad"),
                    doc.getString("departamento")
                );
                docente.setId(doc.getObjectId("_id").toString());
                lista.add(docente);
            }
            return lista;
        } catch (Exception e) {
            throw new DatabaseException("Error al listar docentes: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Docente docente) throws DatabaseException, ValidacionException {
        try {
            if (docente.getId() == null || docente.getId().trim().isEmpty()) {
                throw new ValidacionException("El ID del docente es obligatorio para actualizar");
            }
            
            Document filtro = new Document("_id", new ObjectId(docente.getId()));
            Document actualizacion = new Document("$set", 
                new Document("ci", docente.getCi())
                    .append("nombre", docente.getNombre())
                    .append("edad", docente.getEdad())
                    .append("departamento", docente.getDepartamento()));
            
            long resultado = coleccion.updateOne(filtro, actualizacion).getModifiedCount();
            if (resultado == 0) {
                throw new DatabaseException("No se encontró el docente con ID: " + docente.getId());
            }
        } catch (Exception e) {
            throw new DatabaseException("Error al actualizar docente: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String id) throws DatabaseException {
        try {
            Document filtro = new Document("_id", new ObjectId(id));
            long resultado = coleccion.deleteOne(filtro).getDeletedCount();
            if (resultado == 0) {
                throw new DatabaseException("No se encontró el docente con ID: " + id);
            }
        } catch (Exception e) {
            throw new DatabaseException("Error al eliminar docente: " + e.getMessage(), e);
        }
    }

    @Override
    public Docente buscarPorId(String id) throws DatabaseException {
        try {
            Document doc = coleccion.find(new Document("_id", new ObjectId(id))).first();
            if (doc != null) {
                Docente docente = new Docente(
                    doc.getString("ci"),
                    doc.getString("nombre"),
                    doc.getInteger("edad"),
                    doc.getString("departamento")
                );
                docente.setId(doc.getObjectId("_id").toString());
                return docente;
            }
            return null;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar docente: " + e.getMessage(), e);
        }
    }
    
    public Docente buscarPorNombre(String nombre) throws DatabaseException {
        try {
            Document doc = coleccion.find(new Document("nombre", nombre)).first();
            if (doc != null) {
                Docente docente = new Docente(
                    doc.getString("ci"),
                    doc.getString("nombre"),
                    doc.getInteger("edad"),
                    doc.getString("departamento")
                );
                docente.setId(doc.getObjectId("_id").toString());
                return docente;
            }
            return null;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar docente por nombre: " + e.getMessage(), e);
        }
    }
    
    public Docente buscarPorCi(String ci) throws DatabaseException {
        try {
            Document doc = coleccion.find(new Document("ci", ci)).first();
            if (doc != null) {
                Docente docente = new Docente(
                    doc.getString("ci"),
                    doc.getString("nombre"),
                    doc.getInteger("edad"),
                    doc.getString("departamento")
                );
                docente.setId(doc.getObjectId("_id").toString());
                return docente;
            }
            return null;
        } catch (Exception e) {
            throw new DatabaseException("Error al buscar docente por CI: " + e.getMessage(), e);
        }
    }
}