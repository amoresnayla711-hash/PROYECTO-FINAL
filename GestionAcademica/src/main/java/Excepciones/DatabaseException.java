/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Excepciones;

/**
 *
 * @author USER
 */
public class DatabaseException extends Exception {
    public DatabaseException(String mensaje) {
        super(mensaje);
    }
    
    public DatabaseException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}