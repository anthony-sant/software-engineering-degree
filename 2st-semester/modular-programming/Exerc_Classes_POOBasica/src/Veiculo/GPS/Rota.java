package Veiculo.GPS;

import java.util.List;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Rota {
    private List<Trecho> caminho = new ArrayList<>();
    private LocalDateTime momento;

    public Rota() {
    this.momento = LocalDateTime.now();
    }

    public Rota(LocalDateTime momento) {
        this.momento = momento;
    }

    public LocalDateTime getMomento() {
        return momento;
    }

    public void registrarTrecho(String nomeRua, double distanciaPercorrida){
       caminho.add(new Trecho(nomeRua, distanciaPercorrida));
    }

    public double calcularComprimentoTotal(){
        double total = 0;
        for (Trecho trecho : caminho) {
            total += trecho.getDistanciaPercorrida();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("Distancia total: %.2f", calcularComprimentoTotal());
    }
}
