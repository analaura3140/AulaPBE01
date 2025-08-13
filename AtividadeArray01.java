package aula01;

import java.util.ArrayList;

public class AtividadeArray01 {

	public static void main(String[] args) {
		
	ArrayList<Integer> numeros = new ArrayList<Integer>();
		
		numeros.add(10);
		numeros.add(10);
		numeros.add(10);
		
		int soma=0;
		
		for(int numero : numeros) {
			soma += numero;
		}
	System.out.println("A soma é: " + soma);

	}

}
