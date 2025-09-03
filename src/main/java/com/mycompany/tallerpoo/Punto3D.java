/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerpoo;

/**
 *
 * @author arang
 */
public class Punto3D {
    private int coordenadax; 
    private int coordenaday;
    private int coordenadaz;
    
    public Punto3D(int coordenadax, int coordenaday, int coordenadaz){ 
        this.coordenadax = coordenadax; 
        this.coordenaday = coordenaday;
        this.coordenadaz = coordenadaz;
    }
    
    public String Imprimir(){ 
        return("X = " + coordenadax + " Y = " + coordenaday + " Z = " + coordenadaz);
    }
}
