package aulaCondicional;

import java.util.Scanner;

public class Desafio01 {

	public static void main(String[] args) {

		// Entrada -> informações necessárias

		Scanner ler = new Scanner(System.in);
		double nota01, nota02, nota03, nota04;
		double resultado;
		int resultadoFinal;

		// Processamento -> informações

		System.out.println("Informe a sua primeira nota: ");
		nota01 = ler.nextDouble();
		System.out.println("Informe a sua segunda nota: ");
		nota02 = ler.nextDouble();
		System.out.println("Informe a sua terceira nota: ");
		nota03 = ler.nextDouble();
		System.out.println("Informe a sua ultima nota: ");
		nota04 = ler.nextDouble();

		resultado = (nota01 + nota02 + nota03 + nota04) / 4;

		// Saída -> resultado

		System.out.println("A sua nota é: " + resultado);

		if (resultado >= 6) {
			System.out.println("Você foi aprovado");
		}
		if (resultado < 6) {
			System.out.println("Você foi reprovado");

		}

	}

}
