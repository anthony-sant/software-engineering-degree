package CalculadoraForma;

import CalculadoraForma.util.GeometriaUtils;

public abstract class FormaRetangular extends Forma{
    private double base;
    private double altura;

    protected FormaRetangular (double x1,
                              double y1,
                              double x2,
                              double y2,
                              double x3,
                              double y3){
        super();
        altura = GeometriaUtils.calcularMedidaCaracteristica(x1, y1, x2, y2);
        base = GeometriaUtils.calcularMedidaCaracteristica(x1, y1, x3, y3);
    }

public double getBase() {
    return base;
}

public double getAltura() {
    return altura;
}

    protected double produtoBaseAltura(){
        return base * altura;
    }
}
