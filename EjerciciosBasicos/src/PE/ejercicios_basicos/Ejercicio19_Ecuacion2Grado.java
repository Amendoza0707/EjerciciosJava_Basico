
package PE.ejercicios_basicos;

import java.util.Scanner;

public class Ejercicio19_Ecuacion2Grado {
    // EJERCICIO: PEDIR 3 NUMEROS Y REALIZA LA ECU. 2° Grado:    
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("***** Ecuacion de Segundo Grado *****");
        System.out.print("Ingresa el primer valor para a: ");
        var a = Double.parseDouble(scanner.nextLine());
        System.out.print("Ingresa el segundo valor para b: ");
        var b = Double.parseDouble(scanner.nextLine());
        System.out.print("Ingresa el tercer valor para c: ");
        var c = Double.parseDouble(scanner.nextLine());
        //Para resolver una ecu. utilizas la ecu. general.
        //Esta ecu. arroja 2 resultado.
        var x1 = 0.0;
        var x2 = 0.0;
        var discriminante = (Math.pow(b, 2) - 4 * a * c) / (2 * a);
        if(discriminante > 0){
            x1 = - b + (Math.sqrt(Math.pow(b, 2) - 4 * a * c)) / (2 * a);
            x2 = - b - (Math.sqrt(Math.pow(b, 2) - 4 * a * c)) / (2 * a);
            System.out.println("Las soluciones son: X1 = " + x1 + " y X2 = " + x2);
        }
        else if(discriminante == 0){
            x1 = -b / (2 * a);
            System.out.println("La escuacion tiene una solucion: X1 = " + x1);
        }
        else System.out.println("LA ECU. DE SEGUNDO GRADO NO TIENE SOLUCION"); 
    }
}