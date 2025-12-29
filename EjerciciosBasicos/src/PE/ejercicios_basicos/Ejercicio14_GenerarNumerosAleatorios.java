package PE.ejercicios_basicos;

public class Ejercicio14_GenerarNumerosAleatorios {
        //Generar N° Aleatorios:
    public static void main(String[] args) {
        final var MAX = 10;
        var aleatorio = 0;
        final var MIN = 0;
        for (int i = MIN; i < MAX; i++) {
            aleatorio = (int)(Math.random() * (MAX - MIN +1) + (MIN));
            System.out.print(aleatorio + " ");
        }
        System.out.println("\n");
    }
    
}
