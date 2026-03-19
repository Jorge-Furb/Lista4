package com.example.Lista4;
import java.util.Scanner;


public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Funcionario[] f = new Funcionario[5];
		
		for(int i = 0; i<5; i++) {
			System.out.println("Digite o nome do funcionario: "+(i+1));
			String nome = sc.nextLine();
			System.out.println("Digite o salario do funcionario "+(i+1));
			double salario = Double.parseDouble(sc.nextLine());
			f[i] = new Funcionario(nome,salario);
			//f[i].setNome(nome);  
			//f[i].setSalario(salario);
		}
		System.out.println("Lista de funcionarios:\n-------------------\n");
		for(int i =0; i<5; i++) {
			System.out.println("Funcionario "+(i+1));
			System.out.println("Nome: "+f[i].getNome());
			System.out.printf("Salario: R$%.2f\n",f[i].getSalario());
			System.out.printf("Imposto: R$%.2f",f[i].calcularIrpf());
			System.out.println("\n----\n");
		}
		
		sc.close();
		
	}
}
