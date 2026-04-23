package pctLista;

import java.util.Scanner;

public class Ex03 {

	public static void main(String[] args) {
		Scanner entry = new Scanner(System.in);
		System.out.println("Digite uma sequencia de zeros e uns: ");
		String seq = entry.nextLine();
		
		int uns = 0;
		for (int i = 0; i<seq.length(); i++) {
			char c = seq.charAt(i); //ja fiz a variavel char direto aqui para mais praticidade
			
			if (c=='1') {
				uns++;
			}
		}
		System.out.println("A sequencia tem "+uns+" n°s um.");
		entry.close();
	}

}
