package CalculadoraForma;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RetanguloTest {
    ConjuntoFormas conjunto;

    @BeforeEach
    public void inicializar(){
        conjunto = new ConjuntoFormas();
    }

    @Test
    public void calculaAreaCorretamente(){
        conjunto.armazenarQuadrilateroRetangular(0, 0, 0, 5, 8, 5, 8, 0);
        conjunto.
    }
}
