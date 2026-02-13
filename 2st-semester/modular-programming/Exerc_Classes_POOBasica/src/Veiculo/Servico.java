package Veiculo;
 import Veiculo.GPS.Rota;
import java.util.List;
import java.util.ArrayList;

public class Servico extends Carro {
    public static final int LIMITE_VELOCIDADE = 90;
    private List<Rota> rotas = new ArrayList<>();

    public Servico(String placa){
        super(placa);
    }

    public void registrarRota(Rota rota){
        rotas.add(rota);
    }

    public double kilometragemTotal(){
        double total = 0;
        for (Rota rota : rotas) {
            total += rota.calcularComprimentoTotal();
        }
        return total;
    }

    @Override
    protected int getLimiteVelocidade(){
        return LIMITE_VELOCIDADE;
    }
}
