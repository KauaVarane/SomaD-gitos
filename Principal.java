package View;

import Controller.SomaDigitosController;

public class Principal 
{
	public static void main(String[] args) 
	{
		SomaDigitosController somaDigitosController = new SomaDigitosController();
		int numero = 123456;
		// Validação simples na main
		if (numero >= -999999 && numero <= 999999) 
		{
			int resultado = somaDigitosController.somaDigitos(numero);
			System.out.println("Soma dos dígitos: " + resultado);
		}
		else 
		{
			System.out.println("Número inválido.");
		}
	}
}