package Banco;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CorrenteTest {

private Corrente usuario;

    @BeforeEach
    public void inicializar(){
    usuario = new Corrente ("Carlos", "123456789");
    }

    @Test
    public void sacaLimiteParcialCorretamente(){
        usuario.deposito(500);
        usuario.setLimite(500);
        usuario.saque(750);
        assertEquals(250D, usuario.getCredito(), 0.01);
    }

    @Test
    public void descontaTaxaCorretamente(){
        usuario.deposito(500);
        usuario.setLimite(500);
        usuario.saque(750);
        usuario.deposito(265);
        assertEquals(7.5, usuario.getSaldo(), 0.01);
    }

    @Test
    public void descontaSaldoCorretamente(){
        usuario.deposito(500);
        usuario.setLimite(500);
        usuario.saque(750);
        assertEquals(-250D, usuario.getSaldo(), 0.01);
    }
    @Test
    public void descontaLimiteCorretamente(){
        usuario.deposito(500);
        usuario.setLimite(500);
        usuario.saque(750);
        assertEquals(250D, usuario.getCredito(), 0.01);
    }
    @Test
    public void pagaDividaCorretamente(){
        usuario.deposito(500);
        usuario.setLimite(500);
        usuario.saque(750);
        usuario.deposito(50);
        usuario.deposito(215);
        assertEquals(7.5, usuario.getSaldo(), 0.01);
    }

    @Test
    public void ajustaSaldoDeCreditoCorretamente(){
        usuario.deposito(500);
        usuario.setLimite(500);
        usuario.saque(750);
        usuario.deposito(50);
        assertEquals(300, usuario.getCredito(), 0.01);
    }

    @Test
    public void invalidaUmSaqueAcimaDoSaldoTotal(){
        usuario.deposito(500);
        usuario.setLimite(500);
        assertFalse(usuario.saque(1020));
    }

}
