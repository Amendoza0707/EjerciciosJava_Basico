package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio8_ConcatenarPalabra {
    public static void main(String [] args){
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Dame una palabra: ");
        var palabra = scanner.nextLine();
        var concatenar = "";
        
        while(!palabra.isEmpty()){ //palabra.equals(""); otra forma:
            concatenar += palabra;
            System.out.print("Dame una palabra: ");
            palabra = scanner.nextLine();
        }
        System.out.println(concatenar);
    }   
}