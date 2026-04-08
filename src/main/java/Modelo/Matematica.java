/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Matematica extends Materia {

    public Matematica(double nota) {
        super(nota);
    }

    @Override
    public double calcularPromedio() {
        return nota; // como matematica es solo una nota no necesita como tal calcularse un promedio.
    }

    @Override
    public String toString() {
        return "Matematica: " + nota;
    }
}