package Veiculo;
import Veiculo.GPS.Rota;
import static org.junit.jupiter.api.Assertions.assertEquals;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ServicoTest {
    private Servico Saveiro;
    private Rota r1;
    private Rota r2;
    private Rota r3;
    @BeforeEach
    public void inicializar(){
        Saveiro = new Servico("123456789");
    }

    @BeforeEach
    public void inicializarRotas(){
        r1 = new Rota();
        r1.registrarTrecho("ruaA", 2);
        r1.registrarTrecho("ruaB", 3);
        r1.registrarTrecho("ruaC", 2);
        r2 = new Rota();
        r2.registrarTrecho("ruaA", 1);
        r2.registrarTrecho("ruaB", 1);
        r2.registrarTrecho("ruaC", 1);
        r3 = new Rota();
        r3.registrarTrecho("ruaA", 2);
        r3.registrarTrecho("ruaB", 2);
        r3.registrarTrecho("ruaC", 2);
    }

    @Test
    public void retornaKilometragemTotalCorretamente(){
        Saveiro.registrarRota(r1);
        Saveiro.registrarRota(r2);
        Saveiro.registrarRota(r3);
        assertEquals(16, Saveiro.kilometragemTotal());
    }

    @Test
    public void atendeLimiteVelocidade(){
        Saveiro.acelerar(100);
        assertEquals(90, Saveiro.getVelocidadeAtual());
    }
}
