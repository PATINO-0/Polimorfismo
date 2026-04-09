/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package apppolimorfismo;

/**
 *
 * @author PATINO
 */


import Model.Book;
import Model.Disc;
import Model.Publication;


public class Main {

    public static void main(String[] args) {

        /*
         * Arreglo de tipo Publication.
         * Aquí se aplica polimorfismo porque almacena
         * objetos Book y Disc.
         */
        Publication[] publications = new Publication[4];

        publications[0] = new Book(250, 2020, "Java Fundamentals", 85.50);
        publications[1] = new Disc(75.5f, "Grandes Exitos", 42.00);
        publications[2] = new Book(480, 2024, "Programacion Orientada a Objetos", 120.00);
        publications[3] = new Disc(58.0f, "Musica Instrumental", 35.90);

        System.out.println("=== LISTADO DE PUBLICACIONES ===");

        /*
         * Gracias al polimorfismo, se invoca el toString()
         * correspondiente al objeto real.
         */
        for (Publication publication : publications) {
            System.out.println(publication);
        }
    }
}