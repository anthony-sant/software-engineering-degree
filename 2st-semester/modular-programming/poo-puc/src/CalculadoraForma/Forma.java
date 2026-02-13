package CalculadoraForma;

import java.util.List;
import java.util.ArrayList;

public abstract class Forma {
    protected List<Double> coordenadasX;
    protected List<Double> coordenadasY;

    public Forma (){
        coordenadasX = new ArrayList<>();
        coordenadasY = new ArrayList<>();
    }

    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    public boolean compararArea(Forma forma){
        return this.calcularArea() > forma.calcularArea();
    }

    

}
