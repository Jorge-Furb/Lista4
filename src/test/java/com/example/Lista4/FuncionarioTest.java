package com.example.Lista4;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FuncionarioTest {

    @Test
    void test() {
        double tolerancia = 0.009;

       
        Funcionario f1 = new Funcionario("Yekindar", 850.00);
        FaixaIrpf esperadoFaixa = FaixaIrpf.PRIMEIRA;
        double esperadoImposto = 0.0;
        assertEquals(esperadoFaixa, f1.indentificarFaixIrpf());
        assertEquals(esperadoImposto, f1.calcularIrpf(), tolerancia);

        
        Funcionario f2 = new Funcionario("Yekindar", 2000.00);
        esperadoFaixa = FaixaIrpf.SEGUNDA;
        esperadoImposto = 7.20;
        assertEquals(esperadoFaixa, f2.indentificarFaixIrpf());
        assertEquals(esperadoImposto, f2.calcularIrpf(), tolerancia);

        
        Funcionario f3 = new Funcionario("Yekindar", 2826.66);
        esperadoFaixa = FaixaIrpf.TERCEIRA;
        esperadoImposto = 69.20;
        assertEquals(esperadoFaixa, f3.indentificarFaixIrpf());
        assertEquals(esperadoImposto, f3.calcularIrpf(), tolerancia);

       
        Funcionario f4 = new Funcionario("Yekindar", 3000.00);
        esperadoFaixa = FaixaIrpf.TERCEIRA;
        esperadoImposto = 95.20;
        assertEquals(esperadoFaixa, f4.indentificarFaixIrpf());
        assertEquals(esperadoImposto, f4.calcularIrpf(), tolerancia);

       
        Funcionario f5 = new Funcionario("Yekindar", 4000.00);
        esperadoFaixa = FaixaIrpf.QUARTA;
        esperadoImposto = 263.87;
        assertEquals(esperadoFaixa, f5.indentificarFaixIrpf());
        assertEquals(esperadoImposto, f5.calcularIrpf(), tolerancia);

        
        Funcionario f6 = new Funcionario("Yekindar", 5000.00);
        esperadoFaixa = FaixaIrpf.QUINTA;
        esperadoImposto = 505.64;
        assertEquals(esperadoFaixa, f6.indentificarFaixIrpf());
        assertEquals(esperadoImposto, f6.calcularIrpf(), tolerancia);

        String msgEsperadaSalario = "Erro,valor de salario negativo";
        Exception ex = assertThrows(IllegalArgumentException.class,()->{  
        	Funcionario f7 = new Funcionario("  Yekindar   ", -100);
        });
        assertEquals(msgEsperadaSalario, ex.getMessage());
        
        String msgEsperadaNome = "Nome invalido";
        ex = assertThrows(IllegalArgumentException.class,()->{
        	Funcionario f8 = new Funcionario ("     ", -100);   	
        });
    	assertEquals(msgEsperadaNome,ex.getMessage());
    	
    }
}