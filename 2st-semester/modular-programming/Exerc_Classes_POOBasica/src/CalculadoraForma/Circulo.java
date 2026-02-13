package CalculadoraForma;

import CalculadoraForma.util.GeometriaUtils;

public class Circulo extends Forma{
    private double raio;

    public Circulo(double x1, double y1, double x2, double y2){
        raio = GeometriaUtils.calcularMedidaCaracteristica(x1, y1, x2, y2);
    }

    @Override
    public double calcularArea(){
        return Math.PI * Math.pow(raio, 2);
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }
}
