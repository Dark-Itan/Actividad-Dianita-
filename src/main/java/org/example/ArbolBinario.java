package org.example;

import java.util.Scanner;

public class ArbolBinario {
    Scanner entrada = new Scanner(System.in);

    public void crearArbol(Nodo raizActual){
        System.out.println(raizActual.getInformacion() + " tiene enlace por la izquierda? 1. Si / 2. No");
        int respuestaIzq = entrada.nextInt();
        if (respuestaIzq == 1) {
            System.out.print("Ingrese el valor izquierdo de " + raizActual.getInformacion() + ": ");
            Nodo izquierdo = new Nodo(entrada.nextInt());
            raizActual.setEnlaceIzquierda(izquierdo);
            crearArbol(izquierdo);
        }

        System.out.println(raizActual.getInformacion() + " tiene enlace por la derecha? 1. Si / 2. No");
        int respuestaDer = entrada.nextInt();
        if (respuestaDer == 1) {
            System.out.print("Ingrese el valor derecho de " + raizActual.getInformacion() + ": ");
            Nodo derecho = new Nodo(entrada.nextInt());
            raizActual.setEnlaceDerecho(derecho);
            crearArbol(derecho);
        }
    }

    public void recorrerPreOrden(Nodo raizActual) {
        if (raizActual != null) {
            System.out.print(raizActual.getInformacion() + " ");
            recorrerPreOrden(raizActual.getEnlaceIzquierda());
            recorrerPreOrden(raizActual.getEnlaceDerecho());
        }
    }

    public void recorrerPostOrden(Nodo raizActual) {
        if (raizActual != null) {
            recorrerPostOrden(raizActual.getEnlaceIzquierda()); // Corregido: llamarse a sí mismo
            recorrerPostOrden(raizActual.getEnlaceDerecho());   // Corregido: llamarse a sí mismo
            System.out.print(raizActual.getInformacion() + " ");
        }
    }

    public void recorrerInOrden(Nodo raizActual) {
        if (raizActual != null) {
            recorrerInOrden(raizActual.getEnlaceIzquierda()); // Corregido: llamarse a sí mismo
            System.out.print(raizActual.getInformacion() + " ");
            recorrerInOrden(raizActual.getEnlaceDerecho());   // Corregido: llamarse a sí mismo
        }
    }

    public int calcularTotalNodos(Nodo raizActual) {
        if (raizActual != null) {
            return (1 + calcularTotalNodos(raizActual.getEnlaceIzquierda()) +
                    calcularTotalNodos(raizActual.getEnlaceDerecho()));
        } else {
            return 0;
        }
    }
        public int calcularTotalHojas(Nodo raizActual) {
            if (raizActual != null) {
                if (raizActual.getEnlaceIzquierda() == null && raizActual.getEnlaceDerecho() == null) {
                    return 1;
                } else {
                    return calcularTotalHojas(raizActual.getEnlaceIzquierda()) +
                            calcularTotalHojas(raizActual.getEnlaceDerecho());
                }
            }
            return 0;
    }
}