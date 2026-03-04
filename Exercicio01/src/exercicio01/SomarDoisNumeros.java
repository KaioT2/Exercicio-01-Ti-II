package exercicio01;

import java.util.Scanner;

class SomarDoisNumeros {
	
	public static Scanner ler = new Scanner(System.in);

	public static void main(String [] args) {	
		
		int a =0, b=0, soma=0;
		
		System.out.println("Digite um numero:");
		a = ler.nextInt();
		
		System.out.println("Digite outro numero:");
		b = ler.nextInt();
		
		soma = a + b;
		
		System.out.printf("Soma de %d + %d = %d", a, b, soma);
	}
}
