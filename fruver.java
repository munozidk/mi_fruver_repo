// ANALISIS
/*
* Entradas: 2 entradas: cantidadBanos (double), cantidadManzanas (double)
* Salidas: 5 salidas: subtotalManzanas (double), subtotalBananos (double), totalSinDescuento (double),
* descuentoAplicado (double), totalFinal(double)
* Ejemplo: 2 manzanas y 3 bananos. subtotalManzanas = 2 * 1000 = 2000. subtotalBananos = 3 * 800 = 2400.
* totalSinDescuento = 4400. descuentoAplicado = 440. totalFinal = 4400 - 440 = 3960.
*/
import java.util.Scanner;

public class fruver {
    public static void main(String[] args) {

        final double PRECIO_MANZANA = 1000;
        final double PRECIO_BANANO = 800;
        final double DESCUENTO = 0.1;
        Scanner escaner = new Scanner(System.in);
        
      System.out.println("Ingrese cantidad de manzanas: ");
      double cantidadManzanas = escaner.nextDouble();
      escaner.nextLine();

      System.out.println("Ingrese Cantidad bananos: ");
      double cantidadBananos = escaner.nextDouble();
      escaner.nextLine();

      double subtotalManzanas, subtotalBananos, totalSinDescuento, descuentoAplicado, totalFinal;
      subtotalManzanas = calcularSubtotal(cantidadManzanas, PRECIO_MANZANA);
      subtotalBananos = calcularSubtotal(cantidadBananos, PRECIO_BANANO);
      System.out.println("El subtotal de bananos es: " + subtotalBananos);
      System.out.println("El subototal de manzanas es: " + subtotalManzanas);

      totalSinDescuento = calcularTotalSinDescuento(subtotalManzanas, subtotalBananos);
      descuentoAplicado = calcularDescuento(totalSinDescuento, DESCUENTO);
      totalFinal = calcularTotal(totalSinDescuento, descuentoAplicado);
      

        System.out.println("El total sin descuento es: " + totalSinDescuento);
        System.out.println("El descuento aplicado es: " + descuentoAplicado);
        System.out.println("El total final es: " + totalFinal);


    }
    
    public static double calcularSubtotal(double cantidad, double precio){
        double subtotal = cantidad * precio;
        return subtotal;
    }
    public static double calcularTotalSinDescuento(double subtotal1, double subtotal2){
        double sumaSubtotales = subtotal1 + subtotal2;
        return sumaSubtotales;
    }
    public static double calcularDescuento(double sumaSubtotales, double descuento){
        double descuentoAplicado= sumaSubtotales * descuento;
        return descuentoAplicado;
    }
    public static double calcularTotal(double subTotal, double descuentoAplicado){
        double totalFinal= subTotal - descuentoAplicado;
        return totalFinal;
    }
}