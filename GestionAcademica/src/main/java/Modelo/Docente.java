/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USER
 */
public class Docente extends Persona{
    private String departamento;

    public Docente(String ci, String nombre, int edad, String departamento) {
        super(ci, nombre, edad);
        this.departamento = departamento;
    }
  
    @Override
    public String getTipoPersona() {
        return "DOCENTE";
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
}
