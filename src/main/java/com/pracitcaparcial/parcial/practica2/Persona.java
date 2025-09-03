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
    
    private int id;
    private String nombre;

    public Persona(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
    
    public String identificarPersona(int id) {
        if (id == this.id) {
            return "La persona coindide. Bienvenido " + this.nombre;
        } else {
            return "El id no coincide con la persona.";
        }
    }
    
}
