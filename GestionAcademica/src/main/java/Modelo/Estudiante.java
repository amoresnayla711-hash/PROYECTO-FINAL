/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USER
 */
public class Estudiante extends Persona{
    private String carrera;
    private String semestre;
    private double pga;

    public Estudiante(String ci, String nombre, int edad, String carrera, String semestre, double pga) {
        super(ci, nombre, edad);
        this.carrera = carrera;
        this.semestre = semestre;
        this.pga = pga;
    }
    

    @Override
    public String getTipoPersona() {
        return "ESTUDIANTE";
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public double getPga() {
        return pga;
    }

    public void setPga(double pga) {
        this.pga = pga;
    }
    
}
