package CalculadoraForma;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import CalculadoraForma.util.GeometriaUtils;

public class TrianguloTest {
    ConjuntoFormas conjunto;

    @BeforeEach
    public void inicializar(){
        conjunto = new ConjuntoFormas();
    }

    @Test
    public void calculaCorretamenteHipotenusa() throws Exception{
        TrianguloRetangulo t = new TrianguloRetangulo(0, 0, 3, 0, 0, 4);
        assertEquals(5, t.getHipotenusa());
    }

    @Test
    public void criaTrianguloCorretamente() throws Exception{
        assertTrue(conjunto.armazenarTrianguloRetangulo(0, 0, 3, 0, 0, 4));
    }

    @Test
    public void criaTrianguloCorretamente2() throws Exception{
        TrianguloRetangulo t = new TrianguloRetangulo(0, 0, 3, 0, 0, 4);
    }

    @Test
    public void calcularPerimetroCorretamente() throws Exception{
        TrianguloRetangulo t = new TrianguloRetangulo(0, 0, 3, 0, 0, 4);
            assertEquals(12, t.calcularPerimetro());
    }

    @Test
    public void calculaAreaCorretamente() throws Exception{
        TrianguloRetangulo t = new TrianguloRetangulo(0, 0, 3, 0, 0, 4);
        assertEquals(6, t.calcularArea());
    }
}
