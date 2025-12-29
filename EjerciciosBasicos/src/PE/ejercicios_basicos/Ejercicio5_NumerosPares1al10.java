
package PE.ejercicios_basicos;

public class Ejercicio5_NumerosPares1al10 {
    public static void main(String [] args){     
        
        System.out.println("**** TRABAJANDO CON WHILE...........");
        
        int i = 1;
        while(i <= 10){
            
            if(i % 2 == 0){
            System.out.print(i + " ");
            }
           i++;     
        }
        System.out.println(" ");
        System.out.println("**** TRABAJANDO CON FOR...........");
        
        for(var j = 1; j <= 10; j++){
            if(j % 2 == 0) System.out.print(j + " ");
        }
        System.out.println(" ");
        System.out.println("**** LOS NUMEROS NO DIVISIBLES ENTRE 0 ");
        
        for(var x = 1; x <= 10; x++){
            if(x % 2 != 0) System.out.print(x + " ");
        }
        System.out.println(" ");
    }
    
}
