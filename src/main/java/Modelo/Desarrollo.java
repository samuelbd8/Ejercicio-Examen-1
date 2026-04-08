/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Desarrollo extends Materia {
    private double hardware;
    private double software;

    public Desarrollo(double hardware, double software) {
        super(0); // la nota base se calcula del promedio
        this.hardware = hardware;
        this.software = software;
    }

    @Override
    public double calcularPromedio() {
        return (software + hardware) / 2;
    }

    public void incrementar(double valor) {
        software += valor;
        hardware += valor;
        if (software > 5.0) software = 5.0;
        if (hardware > 5.0) hardware = 5.0;
    }

    public void modificarNotas(double nuevoSoftware, double nuevoHardware) {
        this.software = nuevoSoftware;
        this.hardware = nuevoHardware;
    }

    @Override
    public String toString() {
        return "Software: " + software + ", Hardware: " + hardware
                + ", Promedio: " + calcularPromedio();
    }
}
        