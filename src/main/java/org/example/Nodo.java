package org.example;
import java.util.Scanner;


public class Nodo {
    Scanner entrada = new Scanner(System.in);
    private int informacion;
    private Nodo enlaceDerecho;
    private Nodo enlaceIzquierda;

    public Nodo(int informacion) {
        this.informacion = informacion;
    }
    
    public Nodo() {
    }
    public Nodo getEnlaceDerecho() {
        return enlaceDerecho;
    }

    public Nodo getEnlaceIzquierda() {
        return enlaceIzquierda;
    }

    public int getInformacion() {
        return informacion;
    }

    public void setEnlaceDerecho(Nodo enlaceDerecho) {
        this.enlaceDerecho = enlaceDerecho;
    }
    
    public void setEnlaceIzquierda(Nodo enlaceIzquierda) {
        this.enlaceIzquierda = enlaceIzquierda;
    }

    public void setInformacion(int informacion) {
        this.informacion = informacion;
    }
}
