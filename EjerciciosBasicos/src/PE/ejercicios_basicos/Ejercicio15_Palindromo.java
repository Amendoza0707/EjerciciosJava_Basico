package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio15_Palindromo {
        //Detectar una palabra o frase palindroma:
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.print("Escribe una frase: ");
        var frase = scanner.nextLine().trim();
        
        var invertida = "";
        char caracter;
        for (int i = frase.length() - 1; i >= 0; i--) {
            caracter = frase.charAt(i);
            invertida += caracter;
        }
        if (frase.equals(invertida)) System.out.println("Es palindroma");
        else System.out.println("No es palindromo");
        
    }
}