package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio11_PrecioIGV {
      public static void main(String [] args){
          var scanner = new Scanner(System.in);
          final var IGV = 0.16;
          System.out.println("************* COMPRANDO PRODUCTO *************");
          System.out.print("**** Ingresa el precio del producto: S/");
          var precio = Double.parseDouble(scanner.nextLine());
          var precioIgv = precio * IGV;
          var precioFinal = precio + precioIgv;
          System.out.printf("""
                             %n**** Boleta de Pago ****
                             Precio: S/%.2f
                             IGV:    S/%.2f
                             Total:  S/%.2f
                             """,precio,precioIgv,precioFinal);
      }    
}
