package Biblioteca;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
public class LivroTest {
    Livro livroI = new Livro("Revolução dos Bichos", 208, "George Orwell");
    @Test
    public void calculaAvaliacaoCorretamente(){
        livroI.registrarAvaliacao(5);
        livroI.registrarAvaliacao(3);
        livroI.registrarAvaliacao(2);
        assertEquals(3.33, livroI.mediaAvaliacoes(), 0.01);
    }
    @Test
    public void estimaTempoCorretamente(){
        assertEquals("86:40", livroI.estimativaTempoTotal(0, 25));
    }
}
