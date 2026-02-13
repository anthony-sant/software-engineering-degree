package Calendario;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class DataTest {
    @Test
    public void invalidaDataCorretamente(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Data(30, 2, 2000);
        });
    }
    @Test
    public void somaDataCorretamenteConfereDia(){
        Data aniversario = new Data(05, 02, 2025);
        Data soma = aniversario.somarData(365);
        
        assertAll(
            () -> assertEquals(05, soma.getDia()),
            () -> assertEquals(2, soma.getMes()),
            () -> assertEquals(2026, soma.getAno())
        );
    }
    @Test
    public void calculaDiferencaDeDatasPositiva(){
        Data aniversario = new Data(13, 10, 2005);
        Data atual = new Data(13, 9, 2005);
        assertEquals(30, aniversario.diferencaDias(atual), 0.01);
    }
    @Test
    public void calculaDiferencaDeDatasNegativa(){
        Data aniversario = new Data(13, 10, 2005);
        Data atual = new Data(13, 9, 2005);
        assertEquals(30, atual.diferencaDias(aniversario), 0.01);
    }
    @Test
    public void verificaSeDataEstaNaFrente(){
        Data aniversario = new Data(13, 10, 2005);
        Data atual = new Data(13, 9, 2005);
        assertTrue(aniversario.dataAfrente(atual));
    }
}
