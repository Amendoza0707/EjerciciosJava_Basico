package PE.ejercicios_basicos;
import java.util.Scanner;

class Ejercicio12_HorasMinutosSegundos {
    
    //Solicita un numero en segundos y conviertelo en horas, minuitos y segundos    
    
    public static void main(String [] args){
        var scanner = new Scanner(System.in);
        
        final var SEGUNDOSxHORA = 3600;
        
        System.out.print("*** Ingresa la cantidad de segundos a convertir: ");
        var segundos = Integer.parseInt(scanner.nextLine());
        var horas = segundos / SEGUNDOSxHORA;
        var segundosRestantes = segundos % SEGUNDOSxHORA;
        var minutos = segundosRestantes / 60;
        segundos = segundosRestantes % 60;
        
        System.out.printf("""
                          %nCALCULO DE TIEMPO:
                          Horas:    %d
                          Minutos:  %d
                          Segundos: %d
                          """,horas,minutos,segundos);
    }
}