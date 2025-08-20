/*Hacer ejercicio para verificar si una palabra es palindroma
 * -se lee igual de izq a derecha y al revés
 * 
 * -entrada: frase que es String
 * - sallida: indica si la frase es palindrome o no
 * -proceso:
 * 1. Leer la entrada con serviio nextline()
 * 2. Hacer una subrutina que verifique palíndrome y paso el String por parámetro
 * 3. 
 *      primera frase: OSO
 *      segunda frase volteada: OSO
 *      y luego comparar ambos String.. primeraFrase.equals(segundaFrase)
 */
import java.util.Scanner;

public class palindromes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresar palabra:");
        String palabra = sc.nextLine();   // leer entrada del usuario
        palabra = palabra.toUpperCase();  // pasar a mayúsculas

        boolean esPalindromo = true;

        for (int i = 0; i < palabra.length() / 2; i++) {
            char izq = palabra.charAt(i);
            int x = palabra.length() - 1 - i;
            char der = palabra.charAt(x);

            if (izq != der) {
                esPalindromo = false;
                break;
            }
        }

        if (esPalindromo) {
            System.out.println("Sí es palíndromo");
        } else {
            System.out.println("No es palíndromo");
        }

        sc.close();
    }
}