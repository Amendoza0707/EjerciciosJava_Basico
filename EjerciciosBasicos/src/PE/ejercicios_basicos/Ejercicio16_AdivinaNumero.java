package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio16_AdivinaNumero {
        /*Generar un N° aleatorio entre 1 al 100
        -El usuario debe poner N° entre 1 y 100
        -Si falla, debes indicar al usuario si es <> al nuemero que tiene que acertar
        -El programa termina cuando el usuario acierta, no hay limite
        */
    public static void main(String[] args) {
        final var MAX = 100;
        final var MIN = 1;
        var scanner = new Scanner(System.in);
        var aleatorio = (int)(Math.random() * (MAX - MIN + 1) + (MIN));
        boolean fin = false;
        int numeroUsuario;
        while(!fin){
            do{
            System.out.print("Ingrese un numero: ");
            numeroUsuario = scanner.nextInt();
            if(!(numeroUsuario >= MIN && numeroUsuario <= MAX)){
                    System.out.println("Debes escribir un Num entre 0 y 100");
            }
            } while(!(numeroUsuario >= MIN && numeroUsuario <= MAX));
            
            if(numeroUsuario < aleatorio)
                System.out.println("Es mayor que: " +numeroUsuario);
            else if(numeroUsuario > aleatorio)
                System.out.println("Es menor que: " +numeroUsuario);
            else System.out.println("CORRECTO ...... GANASTE");
            fin = true; 
        }
        
    }
}
