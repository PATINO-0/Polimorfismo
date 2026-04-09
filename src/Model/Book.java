/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author PATINO
 */





public class Book extends Publication {

    private int pageCount;
    private int publicationYear;

    /*
     * Constructor por defecto.
     */
    public Book() {
        super();
        this.pageCount = 0;
        this.publicationYear = 0;
    }

    /*
     * Constructor con atributos propios.
     */
    public Book(int pageCount, int publicationYear) {
        super();
        setPageCount(pageCount);
        setPublicationYear(publicationYear);
    }

    /*
     * Constructor completo.
     */
    public Book(int pageCount, int publicationYear, String title, double price) {
        super(title, price);
        setPageCount(pageCount);
        setPublicationYear(publicationYear);
    }

    /*
     * Retorna el número de páginas.
     */
    public int getPageCount() {
        return pageCount;
    }

    /*
     * Asigna el número de páginas.
     */
    public void setPageCount(int pageCount) {
        if (pageCount < 0) {
            this.pageCount = 0;
        } else {
            this.pageCount = pageCount;
        }
    }

    /*
     * Retorna el año de publicación.
     */
    public int getPublicationYear() {
        return publicationYear;
    }

    /*
     * Asigna el año de publicación.
     */
    public void setPublicationYear(int publicationYear) {
        if (publicationYear < 0) {
            this.publicationYear = 0;
        } else {
            this.publicationYear = publicationYear;
        }
    }

    /*
     * Representación textual del libro.
     */
    @Override
    public String toString() {
        return "Libro -> " + super.toString()
                + ", Número de páginas: " + pageCount
                + ", Año de publicación: " + publicationYear;
    }
}