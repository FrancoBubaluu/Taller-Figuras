/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tallerpoo;

/**
 *
 * @author arang
 */
public class TallerPOO {

    public static void main(String[] args) {
            // Punto
            Punto punto = new Punto(2, 3);
            System.out.println(punto.imprimir());

            // Punto 3D
            Punto3D punto3D = new Punto3D(1, 2, 3);
            System.out.println(punto3D.Imprimir());

            // Línea usando dos puntos
            Punto punto1 = new Punto(0, 0);
            Punto punto2 = new Punto(5, 5);
            Linea l = new Linea(punto1, punto2);
            System.out.println(l.Imprimir());

            // Círculo
            Circulo circulo = new Circulo(1, 1, 10);
            System.out.println(circulo.Imprimir());

            // Rectángulo usando un Punto como esquina
            Punto esquinaRect = new Punto(2, 2);
            Rectangulo r = new Rectangulo(esquinaRect, 4, 6);
            System.out.println(r.Imprimir());

            // Cuadrado usando un Punto como esquina
            Punto esquinaCuad = new Punto(3, 3);
            Cuadrado q = new Cuadrado(esquinaCuad, 5);
            System.out.println(q.imprimir());
    }
}
