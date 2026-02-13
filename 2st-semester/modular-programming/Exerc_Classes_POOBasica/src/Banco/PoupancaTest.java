package Banco;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class PoupancaTest {
    private Poupanca usuario;

    @BeforeEach
    public void inicializar(){
        usuario = new Poupanca("Shoshanna Dreyfus", "123456789");
    }

    @Test
    public void sacaCorretamente(){
        usuario.deposito(500);
        assertTrue(usuario.saque(250));
    }

    @Test
    public void invalidaSaqueAcimaDoSaldo(){
        usuario.deposito(500);
        assertFalse(usuario.saque(1000));
    }

    @Test
    public void aplicaRendimentoCorretamente(){
        usuario.deposito(500);
        usuario.atualizarSaldo();
        assertTrue(usuario.getSaldo() > 500);
    }

    @Test 
    public void confereIntervaloCorretoDeTaxa(){
        assertTrue(usuario.gerarRendimento() > 0.0015 && usuario.gerarRendimento() < 0.0085 );
    }


}
