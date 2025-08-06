package Pratica;

import java.util.Scanner;

public class Exemplo01 {

	public static void main(String[] args) {
		int a, b, c;
		Scanner ler = new Scanner(System.in);
		a = 10;
		System.out.println("Digite um número : ");
		b = ler.nextInt();
		
		try {
			c = a/b;
			System.out.println(c);
		} catch (Exception erro) {
			System.out.println("Não existe divisão por 0.");
		}

	}

}
