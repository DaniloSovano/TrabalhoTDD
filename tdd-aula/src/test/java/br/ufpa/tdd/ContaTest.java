package br.ufpa.tdd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContaTest {

    @Test
    void novaContaIniciaComSaldo0() {
        Conta acc = new Conta();
        assertEquals(0, acc.getSaldo());
    }
    @Test
    void novaContaIniciaComExtratoVazio(){
        Conta conta1 = new Conta();
        assertEquals(0,conta1.getExtrato().size()
        );
    }
    @Test
    void depositoAlteraValorCorretamente(){
        Conta conta2 = new Conta();
        conta2.depositar(10);
        assertEquals(10, conta2.getSaldo());
    }
    @Test
    void lancamentoCorretoDeposito(){
        Conta conta3 = new Conta();
        conta3.depositar(200);
        assertEquals(1, conta3.getExtrato().size());
        assertEquals(true, conta3.getExtrato().get(0).equals("Deposito de R$200"));
    }
    @Test
    void saqueCorreto(){
        Conta conta4 = new Conta();
        conta4.depositar(200);
        conta4.saque(20);
        assertEquals(180,conta4.getSaldo());
    }
    @Test
    void lancamentoCorretoSaque(){
        Conta conta5 = new Conta();
        conta5.depositar(200);
        conta5.saque(20);
        System.out.println(conta5.getExtrato());
        assertEquals(true, conta5.getExtrato().get(1).equals("Saque de R$20"));
    }
    @Test
    void depositoNegativo(){
        Conta conta6 = new Conta();
        assertThrows(Conta.class, () -> conta6.depositar(0));

    }

}