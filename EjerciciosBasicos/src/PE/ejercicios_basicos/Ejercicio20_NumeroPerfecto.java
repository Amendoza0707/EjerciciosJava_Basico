package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio20_NumeroPerfecto {
    /* Ejercicio: Pide un N°por consola e indica si es perfecto:
    -Un N° PERFECTO ES CUANDO SU SUMA DE LOS DIVISORES es igual al N°    
    */
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        
        int natural;
        int suma =0;
        
        do {            
            System.out.print("Ingresa un numero natural: ");
            natural = scanner.nextInt();
            if (!(natural >=0)) System.out.println("Debes escribir un numero mayor a 0");
        } while (!(natural >=0));
                
        for (int i = 1; i <= natural / 2; i++) {
            if(natural % i == 0) suma += i;
        }
        System.out.println( (natural == suma) ? "Es un N perfecto" : "No es perfecto");   
    }
}