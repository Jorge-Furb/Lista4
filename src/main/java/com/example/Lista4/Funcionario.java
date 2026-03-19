package com.example.Lista4;

public class Funcionario {
	private String nome;
	private double salario;
	private static final double F1 = 1903.98;
	private static final double F2 = 2826.6;
	private static final double F3 = 3751.05;
	private static final double F4 = 4664.69;
	
	
	public Funcionario() {
		
	}
	public Funcionario(String nome, double salario) {
		super();
		this.setNome(nome);
		this.setSalario(salario);
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
			if(nome.trim().isEmpty()) {
				throw new IllegalArgumentException("Nome invalido");
			}
			this.nome = nome;
	
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		
		if(salario<0) {
			throw new IllegalArgumentException("Erro,valor de salario negativo");
		}
		this.salario = salario;
		
		
	}
	public FaixaIrpf indentificarFaixIrpf() {
		if(salario<F1) {
			return FaixaIrpf.PRIMEIRA;
		}
		else if(salario<F2) {
			return FaixaIrpf.SEGUNDA;
		}
		else if(salario<F3) {
			return FaixaIrpf.TERCEIRA;
		}
		else if(salario<F4) {
			return FaixaIrpf.QUARTA;
		}
		else if(salario>=F4) {
			return FaixaIrpf.QUINTA;
		}
		else {
			
			return null;
		}
		
	}
	public double calcularIrpf() {
		if(salario<F1) {
			return 0.0;
		}
		else if(salario<F2) {
			return (salario-F1)*0.075;
		}
		else if(salario<F3) {
			return (F2-F1)*0.075+(salario-F2)*0.15;
		}
		else if(salario<F4) {
			return (F2-F1)*0.075+(F3-F2)*0.15+(salario-F3)*0.225;
		}
		else if(salario>=F4) {
			return (F2-F1)*0.075+(F3-F2)*0.15+(F4-F3)*0.225+(salario-F4)*0.275;
		}
		
		else return 0.0;
	}
}
