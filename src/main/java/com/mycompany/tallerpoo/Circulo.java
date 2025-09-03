/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerpoo;

/**
 *
 * @author arang
 */
public class Circulo {
    private int coordenadaX;
    private int coordenadaY; 
    private float radio; 
    
    public Circulo(int coordenadaX, int coordenadaY, float radio){ 
        this.coordenadaX = coordenadaX; 
        this.coordenadaY = coordenadaY; 
        this.radio = radio;
    }
    
    public String Imprimir(){ 
        return("Esquina X = " + coordenadaX + " Esquina Y = " + coordenadaY + " Radio = " + radio);
    }
}
