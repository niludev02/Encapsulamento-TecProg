package br.edu.fatecpg.encapsulamento.model;

public class ContaBancaria {
	 
    private String titular;
    private double saldo;
 
    public String getTitular() {
        return titular;
    }
 
    public double getSaldo() {
        return saldo;
    }
 
    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Deposito de R$ %.2f realizado. Saldo atual: R$ %.2f%n", valor, saldo);
        } else {
            System.out.println("Erro: o valor do deposito deve ser positivo.");
        }
    }
    
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: o valor do saque deve ser positivo.");
        } else if (valor > saldo) {
            System.out.printf("Erro: saldo insuficiente. Saldo atual: R$ %.2f%n", saldo);
        } else {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado. Saldo atual: R$ %.2f%n", valor, saldo);
        }
    }
 
    public void MostrarDados() {
        System.out.println("\n===== Conta Bancaria =====");
        System.out.println("Titular : " + titular);
        System.out.printf ("Saldo   : R$ %.2f%n", saldo);
    }
}
 
