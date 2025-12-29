package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio9_DiaBisiesto {
    public static void main(String [] args){
        var scanner = new Scanner(System.in);
        System.out.println("**** DETECTAR SI ES AÑO BISIESTO.....");
        System.out.print("Inserta el año: ");
        var anio = Integer.parseInt(scanner.nextLine());
        var mensaje = (anio % 4 == 0 && anio % 100 != 0 || anio % 400 == 0) ? "Es Bisiesto" :
                " No es Bisiesto";
        System.out.println("El año " +anio + " " + mensaje);
        
    }
}
