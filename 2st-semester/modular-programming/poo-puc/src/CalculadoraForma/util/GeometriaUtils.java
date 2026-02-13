package CalculadoraForma.util;

public class GeometriaUtils {
    private GeometriaUtils(){}

    public static double calcularMedidaCaracteristica(double x1, 
                                                  double y1, 
                                                  double x2, 
                                                  double y2){
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));                                          
    }
}
