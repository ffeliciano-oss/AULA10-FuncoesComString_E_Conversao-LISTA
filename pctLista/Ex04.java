package pctLista;

import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) {
		Scanner entry = new Scanner(System.in);
		System.out.println("Digite uma palavra");
		String palavra = entry.nextLine();
		String palavra2 = new StringBuilder(palavra).reverse().toString();
		System.out.println(palavra2);
		//fiz igual no exercício 2 só que n fiz nenhuma comparação na hora de imprimir a variável palavra2, imprimindo-a de uma vez
		entry.close();
	}

}
