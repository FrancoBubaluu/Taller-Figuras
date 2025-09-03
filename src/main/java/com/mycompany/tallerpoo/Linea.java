/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerpoo;

/**
 *
 * @author arang
 */
public class Linea {
    private Punto p1;
    private Punto p2;
    
    public Linea(Punto p1, Punto p2){ 
        this.p1 = p1;
        this.p2 = p2; 
    }
    
    public Linea(int x1, int y1, int x2, int y2){ 
        this.p1 = new Punto(x1,y1);
        this.p2 = new Punto(x2,y2);
    }
    
    public String Imprimir(){ 
        return("Punto 1 = " + p1.imprimir() + " Punto 2 = " + p2.imprimir());
    }
}
