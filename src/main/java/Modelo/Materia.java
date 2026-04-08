/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public abstract class Materia {
    protected double nota;

    public Materia(double nota) {
        this.nota = nota;
    }

    public abstract double calcularPromedio();

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }
}
