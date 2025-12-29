package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio13_InvertirCadena {
        //Invertir la cadena
    public static void main(String [] args){
        var scanner = new Scanner(System.in);
        System.out.print("Ingrese una frase: ");
        var frase = scanner.nextLine();
        var invertir = "";
        
        char caracter;
        for (int i = frase.length() - 1; i >= 0; i--) {
            caracter = frase.charAt(i);
            invertir += caracter;
        }
        System.out.println(invertir);
    }
}