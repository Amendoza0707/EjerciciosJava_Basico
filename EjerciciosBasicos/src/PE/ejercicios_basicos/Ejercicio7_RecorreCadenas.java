package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio7_RecorreCadenas {
    public static void main(String [] args){
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("**** RECORRIDO DE CADENAS ****");
        System.out.print("Inserta una frase: ");
        var frase = scanner.nextLine();
        
        for(int i = 0; i < frase.length(); i++){
            var caracter = frase.charAt(i);
            System.out.println("\t"+caracter);
        }
        
    }
    
}
