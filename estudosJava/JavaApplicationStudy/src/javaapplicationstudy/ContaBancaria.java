package javaapplicationstudy;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class ContaBancaria {
    private int numeroConta;
    private double saldo;
    private Pessoa titular;
    
    public ContaBancaria(int numeroConta, Pessoa titular){
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;
    }
    
    public void depositar(double valor){
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
        }else {
            System.out.println("Valor de depósito inválido");
        }
    }
    
    public boolean sacar(double valor){
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso");
            return true;
        }else if (valor > this.saldo){
            System.out.println("Saldo insuficiente. Saldo atual: R$" + this.saldo);
            return false;
        }else {
            System.out.println("Valor de saque inválido.");
            return false;
        }
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public void exibirExtrato() {
        System.out.println("\n --- Extrato da Conta ---");
        System.out.println("Número da conta: " + numeroConta);
        System.out.println("Titular: " + titular.getNome());
        System.out.println("Saldo atual: R$" + saldo);
    }
}
