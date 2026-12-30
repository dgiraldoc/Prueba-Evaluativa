package contable;

public class Facturacion {
    public static double calcular(double subtotal, double descuento) {
        return (subtotal - descuento) * 1.15;
    }
}
