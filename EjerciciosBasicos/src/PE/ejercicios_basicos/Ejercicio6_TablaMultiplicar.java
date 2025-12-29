package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio6_TablaMultiplicar {
    public static void main(String [] args){
        var scanner = new Scanner(System.in);
        System.out.print("Selecciona un N: ");
        var numero = Integer.parseInt(scanner.nextLine());
        
        for(int i = 0; i <= 10; i++){
            System.out.println(i + " x " + numero + " = " + i*numero);
        }
        
    }  
}
