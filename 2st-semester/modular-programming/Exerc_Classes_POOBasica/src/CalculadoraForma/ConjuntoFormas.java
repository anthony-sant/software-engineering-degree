package CalculadoraForma;

import java.util.ArrayList;
import java.util.List;
import CalculadoraForma.util.GeometriaUtils;

public class ConjuntoFormas{
    private List<Forma> Formas = new ArrayList<>();
    public ConjuntoFormas(){}

    public Forma getForma(int i) {
        return Formas.get(i);
    }

    /**
     * Recebe coordenadas de quatro pontos e armazena o quadrilátero retangular
     * correspondente ({@link Quadrado} ou {@link Retangulo}) na lista de formas.
     * 
     * A decisão entre criar um {@link Quadrado} ou um {@link Retangulo} é feita comparando
     * as medidas características entre os pontos informados.
     * 
     * @param x1 coordenada X do Vértice inferior esquerdo.
     * @param y1 coordenada Y do Vértice inferior esquerdo.
     * @param x2 coordenada X do Vértice superior esquerdo.
     * @param y2 coordenada Y do Vértice superior esquerdo.
     * @param x3 coordenada X do Vértice inferior direito.
     * @param y3 coordenada Y do Vértice inferior direito.
     * @param x4 coordenada X do Vértice superior direito.
     * @param y4 coordenada Y do Vértice superior direito.
     */
    public void armazenarQuadrilateroRetangular(
        double x1, 
        double y1, 
        double x2, 
        double y2, 
        double x3, 
        double y3, 
        double x4, 
        double y4){
        if (GeometriaUtils.calcularMedidaCaracteristica(x1, y1, x2, y2) == GeometriaUtils.calcularMedidaCaracteristica(x1, y1, x3, y3)) {
            Formas.add(new Quadrado(x1, y1, x2, y2, x3, y3, x4, y4));
        }else{
            Formas.add(new Retangulo(x1, y1, x2, y2, x3, y3, x4, y4));
        }
    }
    
    /**
     * Recebe as coordenadas de três pontos e armazena um triângulo retângulo na lista de formas.
     * 
     * 
     * @param x1 coordenada X do vértice inferior esquerdo.
     * @param y1 coordenada Y do vértice inferior esquerdo.
     * @param x2 coordenada X do vértice superior esquerdo.
     * @param y2 coordenada Y do vértice superior esquerdo.
     * @param x3 coordenada X do vértice inferior direito.
     * @param y3 coordenada Y do vértice inferior direito.
     * @return true se o triângulo é válido.
     * @throws Exception
     */
    public boolean armazenarTrianguloRetangulo(
        double x1,
        double y1,
        double x2,
        double y2,
        double x3,
        double y3) throws IllegalArgumentException{
        try {
            Formas.add(new TrianguloRetangulo(x1, y1, x2, y2, x3, y3));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void armazenarCirculo(double x1, double y1, double x2, double y2){
        Formas.add(new Circulo(x1, y1, x2, y2));
    }
}

