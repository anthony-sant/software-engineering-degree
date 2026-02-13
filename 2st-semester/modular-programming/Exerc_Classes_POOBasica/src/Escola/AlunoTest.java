package Escola;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
public class AlunoTest {
    Graduacao wawa = new Graduacao("wawa");
    @Test
    public void cadastraNotaCorretamente(){
        wawa.registrarNota(4);
        wawa.registrarNota(5);
        wawa.registrarNota(3);
        assertEquals(4, wawa.calcularNotaFinal(), 0.01);
    }
    @Test
    public void invalidaCadastroDeNota(){
        assertThrows(IllegalArgumentException.class, () -> {
            wawa.registrarNota(15);
        });
    }
    @Test
    public void confereSituacaoCorretamente(){
        wawa.registrarNota(4);
        wawa.registrarNota(5);
        wawa.registrarNota(3);
        wawa.calcularNotaFinal();
        assertEquals("Reavaliação", wawa.situacao());
    }

}
