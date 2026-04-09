/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author PATINO
 */



public class Disc extends Publication {

    private float durationMinutes;

    /*
     * Constructor por defecto.
     */
    public Disc() {
        super();
        this.durationMinutes = 0.0f;
    }

    /*
     * Constructor con atributo propio.
     */
    public Disc(float durationMinutes) {
        super();
        setDurationMinutes(durationMinutes);
    }

    /*
     * Constructor completo.
     */
    public Disc(float durationMinutes, String title, double price) {
        super(title, price);
        setDurationMinutes(durationMinutes);
    }

    /*
     * Retorna la duración en minutos.
     */
    public float getDurationMinutes() {
        return durationMinutes;
    }

    /*
     * Asigna la duración en minutos.
     */
    public void setDurationMinutes(float durationMinutes) {
        if (durationMinutes < 0) {
            this.durationMinutes = 0.0f;
        } else {
            this.durationMinutes = durationMinutes;
        }
    }

    /*
     * Representación textual del disco.
     */
    @Override
    public String toString() {
        return "Disco -> " + super.toString()
                + ", Duración en minutos: " + durationMinutes;
    }
}