package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el valor de la Raiz del arbol: ");
        int valorRaiz = entrada.nextInt();

        Nodo raiz = new Nodo(valorRaiz);
        ArbolBinario miArbol = new ArbolBinario();

        miArbol.crearArbol(raiz);

        System.out.println("\n--- RECORRIDOS ---");

        System.out.print("PreOrden: ");
        miArbol.recorrerPreOrden(raiz);

        System.out.print("\nPostOrden: ");
        miArbol.recorrerPostOrden(raiz);

        System.out.print("\nInOrden: ");
        miArbol.recorrerInOrden(raiz);
        System.out.println();

        System.out.println("\n--- ESTADISTICAS ---");

        int totalNodos = miArbol.calcularTotalNodos(raiz);
        System.out.println("El total de nodos en el arbol es: " + totalNodos);

        int totalHojas = miArbol.calcularTotalHojas(raiz);
        System.out.println("El total de hojas en el arbol es: " + totalHojas);

        entrada.close();
    }
}