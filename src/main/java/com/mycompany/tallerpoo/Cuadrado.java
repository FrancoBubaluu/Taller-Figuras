/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerpoo;

/**
 *
 * @author arang
 */
public class Cuadrado {
    private Punto coordenada;
    private int lado; 
    
    public Cuadrado(Punto coordenada, int lado){ 
        this.coordenada = coordenada;
        this.lado = lado; 
    }
    
    public String imprimir() { 
        return("coordenada = " + coordenada.imprimir() + " Lado = " + lado);
    }
}
