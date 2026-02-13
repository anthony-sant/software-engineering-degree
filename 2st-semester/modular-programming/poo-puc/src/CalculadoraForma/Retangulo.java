package CalculadoraForma;

public class Retangulo extends FormaRetangular{
    public Retangulo(double x1, 
                     double y1, 
                     double x2, 
                     double y2, 
                     double x3, 
                     double y3, 
                     double x4, 
                     double y4){
        super(x1, y1, x2, y2, x3, y3);
        this.coordenadasX.add(x1);
        this.coordenadasY.add(y1);
        this.coordenadasX.add(x2);
        this.coordenadasY.add(y2);
        this.coordenadasX.add(x3);
        this.coordenadasY.add(y3);
        this.coordenadasX.add(x4);
        this.coordenadasY.add(y4);
    }
    @Override
    public double calcularArea(){
        return produtoBaseAltura();
    }
    @Override
    public double calcularPerimetro(){
        return 2 * (this.getBase() + this.getAltura());
    }
}
