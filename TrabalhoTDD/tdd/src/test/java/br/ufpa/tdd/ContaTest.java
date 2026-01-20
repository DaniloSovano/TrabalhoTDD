package br.ufpa.tdd;

import org.junit.jupiter.api.Test;

import java.sql.SQLOutput;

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
    void depositoNegativoOuZero(){
        Conta conta6 = new Conta();
        assertThrows(IllegalArgumentException.class, () -> conta6.depositar(-1));

    }
    @Test
    void saqueNegativoOuZero(){
        Conta conta7 = new Conta();
        assertThrows(IllegalArgumentException.class,() -> conta7.saque(-1
        ));
    }
    @Test
    void saqueMaiorQueSaldo(){
        Conta conta8 = new Conta();
        assertThrows(IllegalArgumentException.class,() -> conta8.saque(5));
    }
    @Test
    void transferenciaNegativaOuZero(){
        Conta conta9 = new Conta();
        Conta conta10 = new Conta();
        conta9.depositar(15);
        assertThrows(IllegalArgumentException.class,() -> conta9.transferir(conta10,0));
    }

    @Test
    void transferenciaExtrato(){
        Conta conta11 = new Conta();
        Conta conta12 = new Conta();
        conta11.depositar(15);
        conta11.transferir(conta12,5);
        assertThrows(IllegalArgumentException.class,() -> conta11.transferir(conta12,0));
        System.out.println(conta11.getExtrato());
        System.out.println(conta12.getExtrato());
    }
    @Test
    void transferenciaSaldoInsuficiente(){
        Conta conta13 = new Conta();
        Conta conta14 = new Conta();
        conta13.depositar(15);
        assertThrows(IllegalArgumentException.class,() -> conta13.transferir(conta14,20));
        System.out.println(conta13.getExtrato());
        System.out.println(conta14.getExtrato());
    }
}