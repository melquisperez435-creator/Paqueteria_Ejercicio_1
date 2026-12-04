/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio1;

public class Paquete {

    // Atributos privados
    private double pesoFisico;
    private double largo;
    private double ancho;
    private double alto;
    private double distancia;

    // Constructor vacío
    public Paquete() {
    }

    // Constructor con parámetros
    public Paquete(double pesoFisico, double largo,
                   double ancho, double alto, double distancia) {
        setPesoFisico(pesoFisico);
        setLargo(largo);
        setAncho(ancho);
        setAlto(alto);
        setDistancia(distancia);
    }

    // Métodos SET
    public void setPesoFisico(double pesoFisico) {
        if (pesoFisico <= 0) {
            throw new IllegalArgumentException(
                "El peso debe ser mayor que cero.");
        }
        this.pesoFisico = pesoFisico;
    }

    public void setLargo(double largo) {
        if (largo <= 0) {
            throw new IllegalArgumentException(
                "El largo debe ser mayor que cero.");
        }
        this.largo = largo;
    }

    public void setAncho(double ancho) {
        if (ancho <= 0) {
            throw new IllegalArgumentException(
                "El ancho debe ser mayor que cero.");
        }
        this.ancho = ancho;
    }

    public void setAlto(double alto) {
        if (alto <= 0) {
            throw new IllegalArgumentException(
                "El alto debe ser mayor que cero.");
        }
        this.alto = alto;
    }

    public void setDistancia(double distancia) {
        if (distancia <= 0) {
            throw new IllegalArgumentException(
                "La distancia debe ser mayor que cero.");
        }
        this.distancia = distancia;
    }

    // Métodos GET
    public double getPesoFisico() {
        return pesoFisico;
    }

    public double getLargo() {
        return largo;
    }

    public double getAncho() {
        return ancho;
    }

    public double getAlto() {
        return alto;
    }

    public double getDistancia() {
        return distancia;
    }

    // Calcular peso volumétrico
    public double calcularPesoVolumetrico() {
        return (largo * ancho * alto) / 5000;
    }

    // Obtener el mayor peso
    public double calcularPesoCobrar() {
        return Math.max(pesoFisico, calcularPesoVolumetrico());
    }

}
