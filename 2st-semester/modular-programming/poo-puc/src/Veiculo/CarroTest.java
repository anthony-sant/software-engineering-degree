package Veiculo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;


public class CarroTest{
    Passeio fiesta = new Passeio("AAAAAAAA");

    @Test
    public void aceleraCorretamente(){
        fiesta.acelerar(50);
        assertEquals(50, fiesta.getVelocidadeAtual(), 0.01);
    }
    @Test
    public void invalidaAceleração(){
        assertThrows(IllegalArgumentException.class, () -> {
            fiesta.acelerar(-5);
        });
    }
    @Test
    public void freiaCorretamente(){
        fiesta.acelerar(50);
        fiesta.frear(25);
        assertEquals(25, fiesta.getVelocidadeAtual(), 0.01);
    }
    @Test
    public void invalidaFreio(){
        assertThrows(IllegalArgumentException.class, () -> {
            fiesta.frear(-5);
        });
    }

}
