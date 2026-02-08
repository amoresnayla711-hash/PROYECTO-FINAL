/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controlador;
import java.util.List;
import Excepciones.DatabaseException;
import Excepciones.ValidacionException;
/**
 *
 * @author USER
 */
public interface DAO<T> {
    void insertar(T objeto) throws DatabaseException, ValidacionException;
    List<T> listar() throws DatabaseException;
    void actualizar(T objeto) throws DatabaseException, ValidacionException;
    void eliminar(String id) throws DatabaseException;
    T buscarPorId(String id) throws DatabaseException;
}
