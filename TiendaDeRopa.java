
package tiendaderopa;

import java.util.InputMismatchException;
import java.util.Scanner;


public class TiendaDeRopa {

    
    public static void main(String[] args) {
        DiscountManager discountManager = DiscountManager.getInstance();
        Scanner scanner = new Scanner (System.in);
        String prenda="";
        double descuento,total,valor=0.0;
        int genero=0;
        
        
        System.out.println("Bienvenidos Al Sistema De Descuentos\n");
        try{
        do{
        System.out.println("Ingrese Genero de la persona 1 Para Hombre 2 Para Mujer");
        genero=scanner.nextInt();
        scanner.nextLine();
        }while(genero>2|| genero <1);
        System.out.println("ingresa prenda (ejemplo: polera manga corta,vestido,pantalon,etc");  
        
        prenda=scanner.nextLine();
        
            System.out.println("ingresa Valor de la prenda");
            valor=scanner.nextDouble();
        }catch(InputMismatchException e){
            System.out.println("Caracter no válido, por favor intente de nuevo");
            scanner.nextLine();
        }  
        
        //boleta
        descuento = discountManager.calcularDescuento(genero, valor);
        total = valor - descuento;
        System.out.println("Prenda: "+prenda);
        System.out.println("Precio original: "+ valor);
        System.out.println("Descuento: "+descuento);
        System.out.println("Precio Final: "+total);
    }
    
}
