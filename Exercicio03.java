package Pratica;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		double x;
		
		System.out.println("Digite um nota");
		x=ler.nextDouble();
		
		if (x>=6)
			System.out.println("Voce esta aprovado!");
		else if (x<6 && x>=4)
			System.out.println("Exame.");
		else
			System.out.println("Reprovado.");

	}

}
