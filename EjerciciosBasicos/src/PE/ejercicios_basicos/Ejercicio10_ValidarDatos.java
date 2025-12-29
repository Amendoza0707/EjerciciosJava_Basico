package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio10_ValidarDatos {
    public static void main(String [] args){
        var scanner = new Scanner(System.in);
        System.out.println("***** VALIDAR UN NUMERO ****");
        var numero = 0;
        
        do{
            System.out.print("Escribe un Numero: ");
            numero = Integer.parseInt(scanner.nextLine());
           /* var mensaje = !(numero >= 0 && numero <= 10) ? "Error Numero Invalido"
                    : "Gracias";
            System.out.println(mensaje);
           */
            System.out.print( !(numero >= 0 && numero <= 10) ? "Error!!! ": "" );
           
        }while(!(numero >= 0 && numero <= 10));
        
        System.out.println("El numero " + numero + " esta entre 0 y 10");
    }
}