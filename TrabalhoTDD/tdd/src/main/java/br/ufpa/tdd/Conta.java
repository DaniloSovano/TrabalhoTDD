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
            throw new IllegalArgumentException("O valor do depósito deve ser menor ou igual a 0");
        }
        saldo += valor;
        String deposito = "Deposito de R$";
        deposito += Integer.toString(valor);
        lancamento(deposito);


    }

    public void saque(int valor){
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do Saque deve ser menor ou igual a 0");
        }else if(valor > this.getSaldo()){
            throw new IllegalArgumentException(("O valor do Saque deve ser menor ou igual ao saldo"));
        }
        saldo -= valor;
        String saque = "Saque de R$";
        saque += Integer.toString(valor);
        lancamento(saque);
    }
    public void transferir(Conta conta, int valor){
        if (valor <= 0){
            throw new IllegalArgumentException("O valor da Transferencia deve ser maior que 0");
        } else if(valor > this.getSaldo()){
            throw new IllegalArgumentException(("O valor da Transferencia deve ser menor ou igual ao saldo"));
        }
        this.saldo -= valor;
        String remetente = "Tranferencia de R$";
        remetente += Integer.toString(valor);
        this.lancamento(remetente);

        String destinatario = "Tranferencia Recebida de R$";
        destinatario += Integer.toString(valor);
        conta.lancamento(destinatario);
        conta.saldo += valor;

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