package br.edu.fatecpg.encapsulamento.model;

public class Carro {
	 
    private String marca;
    private String modelo;
    private int ano;
    private double capacidadeTanque;
 
    public String getMarca() {
        return marca;
    }
 
    public String getModelo() {
        return modelo;
    }
 
    public int getAno() {
        return ano;
    }
 
    public double getCapacidadeTanque() {
        return capacidadeTanque;
    }
 
    public void setMarca(String marca) {
        this.marca = marca;
    }
 
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
 
    public void setAno(int ano) {
        this.ano = ano;
    }
 
    public void setCapacidadeTanque(double capacidadeTanque) {
        this.capacidadeTanque = capacidadeTanque;
    }

    public double calcularCustoTanqueCheio(double valorGasolina) {
        return capacidadeTanque * valorGasolina;
    }
 
    public void MostrarDados() {
        System.out.println("\n===== Dados do Carro =====");
        System.out.println("Marca           : " + marca);
        System.out.println("Modelo          : " + modelo);
        System.out.println("Ano             : " + ano);
        System.out.printf ("Capacidade tanque: %.1f L%n", capacidadeTanque);
    }
}
 

