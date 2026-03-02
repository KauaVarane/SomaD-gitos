/*
 *Escreva uma função recursiva que calcule a soma dos dígitos de um número inteiro. Por
exemplo, se a entrada for 123, portanto 1+2+3, logo, a saída deverá ser 6. 
 
 */

package Controller;

public class SomaDigitosController 
{
	public SomaDigitosController() 
	{
		super();
	}
	public int somaDigitos(int numero) 
	{
		// Tratamento para número negativo
		if (numero < 0) 
		{
			numero = numero * -1;
		}
		// Condição de parada:
		// Quando o número for menor que 10, significa que ele possui apenas um dígito.
		// Então retornamos ele mesmo.
		if (numero < 10) 
		{
			return numero;
		}
		else 
		{
			// Relação da chamada recursiva:
			// A soma dos dígitos de n é o último dígito (n % 10)
			// somado com a soma dos dígitos do número sem o último dígito (n / 10).
			
			return (numero % 10) + somaDigitos(numero / 10);
		}
	}
}