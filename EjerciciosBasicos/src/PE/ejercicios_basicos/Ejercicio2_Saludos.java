package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio2_Saludos {
    public static void main(String [] args){
        
        var scanner = new Scanner(System.in);
        System.out.print("Ingresa tu nombre: ");
        var nombre = scanner.nextLine();
        System.out.println("Hola " + nombre + ". Bienvenido al programa");
    }
}
