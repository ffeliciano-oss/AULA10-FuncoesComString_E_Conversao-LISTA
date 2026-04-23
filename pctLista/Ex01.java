package pctLista;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		Scanner entry = new Scanner(System.in);
		System.out.println("Digite uma frase: ");
		String palavra = entry.nextLine();
		System.out.println("A frase tem "+palavra.length()+" caracteres");
		System.out.println("\nFrase com tudo em maíusculo: ");
		palavra=palavra.toUpperCase();
		System.out.println(palavra);
		System.out.println("\nNúmero de vogais na frase: ");
		
		char p2;
		int vogais = 0;
		for (int i = 0; i<palavra.length(); i++) {
			p2 = palavra.charAt(i);
			if (p2=='A' || p2=='E' || p2=='I' || p2=='O' || p2=='U') { //tentei fazer com String = p2 mas o eclipse falou que estava errado e que estaria correto caso coloca-se char, após isso funcionou
				vogais++;
			}
		}
		System.out.println(vogais);
		entry.close();
	}

}
