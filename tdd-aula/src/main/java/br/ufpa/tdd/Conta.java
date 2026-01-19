package br.ufpa.tdd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Conta {
    private int saldo;
    private ArrayList<String> extrato = new ArrayList<String>();

    public Conta() {
        saldo = 0;

    }
    public void lancamento(String lan){
        extrato.add(lan);

    }
    public void depositar(int valor){
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor menor ou igual a 0");
        }
        saldo += valor;
        String deposito = "Deposito de R$";
        deposito += Integer.toString(valor);
        lancamento(deposito);


    }
    public void saque(int valor){
        saldo -= valor;
        String saque = "Saque de R$";
        saque += Integer.toString(valor);
        lancamento(saque);
    }


    //Getters e Setters
    public ArrayList<String> getExtrato() {
        return extrato;
    }
    public void setExtrato(ArrayList<String> extrato) {
        this.extrato = extrato;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }
}