package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio4_CualEsMayor {
    
    public static void main(String []args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("**** DETECTANDO EL N MAYOR ****");
        System.out.print("Ingresa el primer valor: ");
        var valor1 = Integer.parseInt(scanner.nextLine());
        System.out.print("Ingresa el segundo valor: ");
        var valor2 = Integer.parseInt(scanner.nextLine());
        
        /*if(valor1 < valor2) System.out.println(valor1 + " en menor que " + valor2);
        else if (valor1 > valor2) System.out.println(valor1 + " en mayor que " + valor2);
        else System.out.println(valor1 + " en igual que: " + valor2);
        */ 
        var mensaje = (valor1<valor2)? "menor que " : (valor1>valor2)? "mayor que " : "es igual a ";
        System.out.println(valor1 + " " + mensaje + valor2);
        
    }
    
}
