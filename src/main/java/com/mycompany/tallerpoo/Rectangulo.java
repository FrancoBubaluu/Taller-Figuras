/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerpoo;

/**
 *
 * @author arang
 */
public class Rectangulo  {
    protected Punto coordenada;
    protected int lado1;
    protected int lado2; 
    
    public Rectangulo(Punto coordenada, int lado1, int lado2){ 
        this.coordenada = coordenada;
        this.lado1 = lado1; 
        this.lado2 = lado2;
    }
    
    public String Imprimir(){ 
        return("Esquina:  = " + coordenada.imprimir() + " Lado 1 = " + lado1 + " Lado 2  = " + lado2);
    }
    
    
}
