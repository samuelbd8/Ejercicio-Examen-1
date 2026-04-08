/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Estudiante extends Persona {

    private Matematica matematica;
    private Desarrollo desarrollo;

    public Estudiante(int codigo, String nombre, Matematica matematica, Desarrollo desarrollo) {
        super(codigo, nombre);
        this.matematica = matematica;
        this.desarrollo = desarrollo;
    }

    public double calcularDefinitiva() {
        // Polimorfismo: se llama calcularPromedio() en cada Materia
        return (desarrollo.calcularPromedio() * 0.55) + (matematica.calcularPromedio() * 0.45);
    }

    public String aprueba() {
        return calcularDefinitiva() >= 3.0 ? "SI APRUEBA" : "NO APRUEBA";
    }

    public void incrementarDesarrollo(double valor) {
        desarrollo.incrementar(valor);
    }

    public void modificarMatematica(double nuevaNota) {
        matematica.setNota(nuevaNota);
    }

    public void modificarDesarrollo(double software, double hardware) {
        desarrollo.modificarNotas(software, hardware);
    }

    @Override
    public String obtenerInfo() {
        return "Codigo: " + codigo
                + " | Nombre: " + nombre
                + " | " + desarrollo.toString()
                + " | Matematica: " + matematica.calcularPromedio()
                + " | Definitiva: " + calcularDefinitiva()
                + " | " + aprueba();
    }

    public Matematica getMatematica() { return matematica; }
    public Desarrollo getDesarrollo() { return desarrollo; }
}



