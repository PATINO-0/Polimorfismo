/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author PATINO
 *
 */


public class Publication {

    private String title;
    private double price;

    /*
     * Constructor por defecto.
     */
    public Publication() {
        this.title = "";
        this.price = 0.0;
    }

    /*
     * Constructor con parámetros.
     */
    public Publication(String title, double price) {
        setTitle(title);
        setPrice(price);
    }

    /*
     * Retorna el título.
     */
    public String getTitle() {
        return title;
    }

    /*
     * Asigna el título.
     */
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            this.title = "Sin título";
        } else {
            this.title = title.trim();
        }
    }

    /*
     * Retorna el precio.
     */
    public double getPrice() {
        return price;
    }

    /*
     * Asigna el precio.
     */
    public void setPrice(double price) {
        if (price < 0) {
            this.price = 0.0;
        } else {
            this.price = price;
        }
    }

    /*
     * Representación textual de la publicación.
     */
    @Override
    public String toString() {
        return "Título: " + title + ", Precio: $" + price;
    }
}