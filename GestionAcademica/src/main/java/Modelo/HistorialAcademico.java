/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USER
 */
public class HistorialAcademico {
    private String nombreEstudiante;
    private String carrera;
    private String semestre;
    private double pgaGlobal;

    public HistorialAcademico(String nombreEstudiante, String carrera, String semestre, double pgaGlobal) {
        this.nombreEstudiante = nombreEstudiante;
        this.carrera = carrera;
        this.semestre = semestre;
        this.pgaGlobal = pgaGlobal;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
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

    public double getPgaGlobal() {
        return pgaGlobal;
    }

    public void setPgaGlobal(double pgaGlobal) {
        this.pgaGlobal = pgaGlobal;
    }
    
    
}
