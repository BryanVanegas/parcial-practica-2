/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pracitcaparcial.parcial.practica2;

/**
 *
 * @author BryanVanegas
 */
public class Persona {
    
    private int cedula;
    private String nombre;
    private String apellido;

    public Persona(int cedula, String nombre, String apellido) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
    }
    
    public String identificarPersona(int cedula) {
        if (cedula == this.cedula) {
            return "La persona coindide. Bienvenido " + this.nombre + " " + this.apellido;
        } else {
            return "El id no coincide con la persona.";
        }
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
}
