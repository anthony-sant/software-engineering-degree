package Escola;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PosGradTest {
    PosGrad Aluno;

    @BeforeEach
    public void inicializar(){
        Aluno = new PosGrad("Caio");
    }

    @Test
    public void confereSituacaoCorretamente(){
        Aluno.registrarNota(10);
        Aluno.registrarNota(8);
        Aluno.registrarNota(7);
        Aluno.setTemMonografia(true);
        Aluno.notaFinal = Aluno.calcularNotaFinal();
        assertEquals("Aprovado", Aluno.situacao());
    }
}
