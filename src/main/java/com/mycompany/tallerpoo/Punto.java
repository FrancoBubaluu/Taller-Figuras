/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerpoo;

/**
 *
 * @author arang
 */
public class Punto {
    protected int coordenadax;
    protected int coordenaday; 
    
    public Punto(int coordenadax, int coordenaday) { 
        this.coordenadax = coordenadax;
        this.coordenaday = coordenaday;                 
    }
    
    public String imprimir() { 
        return("X = " + coordenadax + " Y = " + coordenaday);
    }
}
