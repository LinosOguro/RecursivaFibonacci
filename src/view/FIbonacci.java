package view;

import java.util.Scanner;

import controller.FibonacciController;

public class FIbonacci {

	public static void main(String[] args) {
		FibonacciController fc = new FibonacciController();
		Scanner ler = new Scanner(System.in);
		
		int n;
		
		do {
			System.out.println("Insira um número entre 1 e 20:");
			n = ler.nextInt();
		} while (n < 1 || n > 20);
		
		int resultado = fc.fib(n);
		System.out.println("O número da posição " + n + " na sequência de Fibonacci é: " + resultado);
		
		ler.close();
	}
}
