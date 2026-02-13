package CalculadoraForma;

import CalculadoraForma.util.GeometriaUtils;

public class TrianguloRetangulo extends FormaRetangular {
    private double hipotenusa;

    public TrianguloRetangulo(double x1,
                              double y1,
                              double x2,
                              double y2,
                              double x3,
                              double y3) throws Exception{
    super(x1, y1, x2, y2, x3, y3);
    coordenadasX.add(x1);
    coordenadasY.add(y1);
    coordenadasX.add(x2);
    coordenadasY.add(y2);
    coordenadasX.add(x3);
    coordenadasY.add(y3);
    hipotenusa = GeometriaUtils.calcularMedidaCaracteristica(x2, y2, x3, y3);
    validarTriangulo();                  
    }

    public double getHipotenusa(){
        return hipotenusa;
    }

    @Override
    public double calcularArea(){
        return produtoBaseAltura()/2;
    }

    @Override
    public double calcularPerimetro() {
        return this.getBase() + this.getAltura() + hipotenusa;
    }

    public void validarTriangulo() throws Exception{
        if(!((this.getAltura() + this.getBase() > hipotenusa) 
        && (this.getAltura() + hipotenusa > this.getBase())
        && (this.getBase() + hipotenusa > this.getAltura()))){
            throw new Exception ("Triangulo não existe!");
        }
    }
}
