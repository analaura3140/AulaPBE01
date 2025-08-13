package aula01;

import java.util.ArrayList;

public class AtividadeArray02 {

	public static void main(String[] args) {
		
ArrayList<Integer> numeros = new ArrayList<Integer>();
		
		numeros.add(10);
		numeros.add(20);
		numeros.add(13);
		
		ArrayList<Integer> pares = new ArrayList<Integer>();

		for(int numero : numeros) {
			if(numero%2==0) {
				pares.add(numero);
			}
		}
		System.out.println("Os números pares são: " + pares);

	}

}
