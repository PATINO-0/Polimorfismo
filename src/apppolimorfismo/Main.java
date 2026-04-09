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
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        /*
         * Publicaciones quemadas en código.
         */
        Publication[] predefinedPublications = new Publication[4];

        predefinedPublications[0] = new Book(250, 2020, "Java Fundamentals", 85.50);
        predefinedPublications[1] = new Disc(75.5f, "Grandes Exitos", 42.00);
        predefinedPublications[2] = new Book(480, 2024, "Programacion Orientada a Objetos", 120.00);
        predefinedPublications[3] = new Disc(58.0f, "Musica Instrumental", 35.90);

        System.out.println("=== LISTADO DE PUBLICACIONES QUEMADAS EN CÓDIGO ===");
        for (Publication publication : predefinedPublications) {
            System.out.println(publication);
        }

        /*
         * Se solicita al usuario la cantidad de publicaciones a registrar.
         */
        int userCount = Integer.parseInt(
                JOptionPane.showInputDialog(null,
                        "¿Cuántas publicaciones desea registrar?",
                        "Registro de publicaciones",
                        JOptionPane.QUESTION_MESSAGE)
        );

        /*
         * Arreglo para almacenar las publicaciones ingresadas por el usuario.
         */
        Publication[] userPublications = new Publication[userCount];

        /*
         * Se capturan los datos de cada publicación usando JOptionPane.
         */
        for (int i = 0; i < userPublications.length; i++) {

            String[] options = {"Libro", "Disco"};

            int option = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione el tipo de publicación para el registro #" + (i + 1),
                    "Tipo de publicación",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            String title = JOptionPane.showInputDialog(
                    null,
                    "Ingrese el título:",
                    "Registro de publicación",
                    JOptionPane.QUESTION_MESSAGE
            );

            double price = Double.parseDouble(
                    JOptionPane.showInputDialog(
                            null,
                            "Ingrese el precio:",
                            "Registro de publicación",
                            JOptionPane.QUESTION_MESSAGE
                    )
            );

            /*
             * Si el usuario selecciona Libro.
             */
            if (option == 0) {
                int pageCount = Integer.parseInt(
                        JOptionPane.showInputDialog(
                                null,
                                "Ingrese el número de páginas:",
                                "Registro de libro",
                                JOptionPane.QUESTION_MESSAGE
                        )
                );

                int publicationYear = Integer.parseInt(
                        JOptionPane.showInputDialog(
                                null,
                                "Ingrese el año de publicación:",
                                "Registro de libro",
                                JOptionPane.QUESTION_MESSAGE
                        )
                );

                userPublications[i] = new Book(pageCount, publicationYear, title, price);
            } else {
                /*
                 * Si el usuario selecciona Disco.
                 */
                float durationMinutes = Float.parseFloat(
                        JOptionPane.showInputDialog(
                                null,
                                "Ingrese la duración en minutos:",
                                "Registro de disco",
                                JOptionPane.QUESTION_MESSAGE
                        )
                );

                userPublications[i] = new Disc(durationMinutes, title, price);
            }
        }

        /*
         * Se construye un mensaje para mostrar las publicaciones ingresadas.
         */
        StringBuilder message = new StringBuilder();
        message.append("=== PUBLICACIONES INGRESADAS ===\n\n");

        for (Publication publication : userPublications) {
            message.append(publication).append("\n");
        }

        /*
         * Se muestran las publicaciones ingresadas en una ventana.
         */
        JOptionPane.showMessageDialog(
                null,
                message.toString(),
                "Resultado del registro",
                JOptionPane.INFORMATION_MESSAGE
        );

        /*
         * También se imprimen en consola las publicaciones ingresadas por el usuario.
         */
        System.out.println("\n=== LISTADO DE PUBLICACIONES INGRESADAS POR EL USUARIO ===");
        for (Publication publication : userPublications) {
            System.out.println(publication);
        }
    }
}