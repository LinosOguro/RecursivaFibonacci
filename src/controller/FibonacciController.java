package controller;

public class FibonacciController {

	public FibonacciController() {
		super();
	}
	
	public int fib(int n) {
//		Condição de parada
		if (n == 1 || n == 2) {
			return 1;
		} else {
//			Chamada da recursiva
			return fib(n - 1) + fib(n - 2);
		}
	}
}
