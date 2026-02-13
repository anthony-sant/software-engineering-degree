package CalculadoraForma;

import java.util.ArrayList;
import java.util.List;
import CalculadoraForma.util.GeometriaUtils;

public class ConjuntoFormas{
    private List<Forma> Formas = new ArrayList<>();

    public ConjuntoFormas(){}

    public boolean armazenarFormaRetangular(double x1, 
                                  double y1, 
                                  double x2, 
                                  double y2, 
                                  double x3, 
                                  double y3, 
                                  double x4, 
                                  double y4){
        if (GeometriaUtils.calcularMedidaCaracteristica(x1, y1, x2, y2) == GeometriaUtils.calcularMedidaCaracteristica(x1, y1, x3, y3)) {
            Formas.add(new Quadrado(x1, y1, x2, y2, x3, y3, x4, y4));
            return true;
        }else{
            Formas.add(new Retangulo(x1, y1, x2, y2, x3, y3, x4, y4));
            return true;
        }
    }
    public boolean armazenarTriangulo(double x1,
                                  double y1,
                                  double x2,
                                  double y2,
                                  double x3,
                                  double y3) throws Exception{
        
        try {
            Formas.add(new TrianguloRetangulo(x1, y1, x2, y2, x3, y3));
            return true;
        } catch (Exception e) {
            throw new Exception("Erro: Triangulo não existe");
        }
    }

    }

