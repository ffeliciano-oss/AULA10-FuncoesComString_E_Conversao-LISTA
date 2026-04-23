package pctLista;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		Scanner entry = new Scanner(System.in);
		System.out.println("Digite uma palavra");
		String txt = entry.nextLine();
		String txt2 = new StringBuilder(txt).reverse().toString();
		//StringBuilder pega a String original e cria uma nova, ou seja, constrói uma nova String que tem capacidade de ser modificada; 
		//O reverse inverte a ordem das caracteres da String original;
		//toString converte o valor de StringBuilder para String novamente
		System.out.println(txt.equalsIgnoreCase(txt2)? "É um palíndromo" : "Não é um palíndromo");
		entry.close();
	}

}
