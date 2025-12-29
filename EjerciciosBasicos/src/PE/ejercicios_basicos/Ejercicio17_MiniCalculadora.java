package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio17_MiniCalculadora {
    public static void main(String[] args) {
        System.out.println("");
        var scanner = new Scanner(System.in);
        boolean salir = false;
        var opcion = 0;
        
        while(!salir){
            System.out.println("*************************************");
            System.out.print("Ingresa el primer numero: ");
            var numero1 = Integer.parseInt(scanner.nextLine());
            System.out.print("Ingresa el segundo numero: ");
            var numero2 = Integer.parseInt(scanner.nextLine());
            System.out.println("Ingresa la operacion a realizar: ");
            System.out.println("1. Suma.");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.println("5. Modulo / Residuo");
            System.out.println("6. Salir");
            
            try{
                System.out.print("Seleccione una opcion: ");
                opcion = Integer.parseInt(scanner.nextLine());
                switch(opcion){
                    case 1 -> {
                    var resultado = numero1 + numero2;
                System.out.println("El resultado de la suma es: " + resultado);
                }
                case 2 -> {
                    var resultado = numero1 - numero2;
                    System.out.println("El resultado de la resta es: " + resultado);
                }
                case 3 -> {
                    var resultado = numero1 * numero2;
                    System.out.println("El resultado de la multiplicacion es: " + resultado);
                }
                case 4 -> {
                    var resultado = numero1 / numero2;
                    if(numero2 == 0) System.out.println("No se puede dividir entre 0");
                    else System.out.println("El resultado de la division es: " + resultado);
                }
                case 5 ->{
                    var resultado = numero1 % numero2;
                    System.out.println("El residuo es: " + resultado);
                }
                case 6 -> salir = true;
                default -> System.out.println("Ingresa una opcion correcta"); 
                }
            }catch(RuntimeException e){
                System.out.println("ERROR!!!! REINICIA EL PROGRANA . DIVISDISTE ENTRE 0");
            }     
        }
    }
}