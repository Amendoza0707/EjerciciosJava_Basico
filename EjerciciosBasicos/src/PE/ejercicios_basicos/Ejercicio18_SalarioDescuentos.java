package PE.ejercicios_basicos;
import java.util.Scanner;

public class Ejercicio18_SalarioDescuentos {
        /* PROBLEMA A RESOLVER:
           - EL USUARIO DEBE INGRESAR SU SALARIO DIARIO. Y PONER SU PUESTO.
           - SI ES DRIVER COBRARA 200 DIARIO - RECIBIRA 200 MAS SI TRABAJO MAS DE 10 DIAS.
           - SI ES HELPER COBRARA 160 DIARIO - RECIBIRA 160 MAS SI TRABAJO MAS DE 10 DIAS.
           - SI ES DISPACHER COBRARA 180 DIARIO - RECIBIRA 180 MAS SI TRABAJO MAS DE 10 DIAS.
           * UTILIZA UN ENUMERADO PARA ALMACENAR LOS PUESTOS DE TRABAJO.
        */
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var diasTrabajados = 0;
        var salario = 0;
        System.out.println("**** CALCULO DE SALARIO QUINCENAL POR PUESTO ****");
        System.out.print("Ingresa días trabajados en la quincena: ");
        diasTrabajados = Integer.parseInt(scanner.nextLine());
        System.out.print("Escribe tu salario diario: ");
        salario = Integer.parseInt(scanner.nextLine());
        System.out.print("Escribe tu puesto de Trabajo: ");
        var puesto = scanner.nextLine().toUpperCase().trim();
        boolean existe = false;
        for (PuestoTrabajo p:PuestoTrabajo.values()) {
            if(puesto.equals(p.name())){
                existe = true;
            }
        }
        var salariototal = 0;
        if(existe){
            PuestoTrabajo p = PuestoTrabajo.valueOf(puesto);
            switch (p) {
                case DRIVER -> {
                    if(diasTrabajados >= 10) {
                        salariototal = (diasTrabajados * salario) + 200;
                        System.out.println("Se le da bono de $200 y cobrara: " + salariototal);
                    }
                    else{
                        salariototal = diasTrabajados * salario;
                        System.out.println("No recibe bono, usted cobrara: " + salariototal);
                    }
                }
                case HELPER ->{
                    if(diasTrabajados >= 10) {
                        salariototal = (diasTrabajados * salario) + 160;
                        System.out.println("Se le da bono de $160 y cobrara: " + salariototal);
                    }
                    else{
                        salariototal = diasTrabajados * salario;
                        System.out.println("No recibe bono, usted cobrara: " + salariototal);
                    }
                }
                case DISPACHER ->{
                    if(diasTrabajados >= 10) {
                        salariototal = (diasTrabajados * salario) + 180;
                        System.out.println("Se le da bono de $180 y cobrara: " + salariototal);
                    }
                    else{
                        salariototal = diasTrabajados * salario;
                        System.out.println("No recibe bono, usted cobrara: " + salariototal);
                    }
                }
                default -> System.out.println("INTRODUZCA UN PUESTO DE TRABAJO OFICIAL !!!!!");
            }
        }else System.out.println("ESE PUESTO DE TRABAJO NO EXISTE");
    }
}