
package tiendaderopa;

public class DiscountManager {
    private static DiscountManager instance;
    
    private DiscountManager(){}
    
    public static DiscountManager getInstance(){
        if (instance==null) {
            instance = new DiscountManager(); 
        }
        return instance;
    }
    
    public double calcularDescuento (int genero,double precio){
        double descuento =0;
        if (genero==1) {
            descuento= precio *0.10;
        }else if (genero==2) {
            descuento = precio * 0.05;
        }
        return descuento;
    }
    public double aplicarDescuento (int genero , double precio){
        double descuento = calcularDescuento(genero,precio);
        return precio- descuento;
    }
}
