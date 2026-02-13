package Veiculo.GPS;

public class Trecho {
    protected String nomeRua;
    protected double distanciaPercorrida;

    public Trecho(String nomeRua, double distanciaPercorrida){
        this.nomeRua = nomeRua;
        this.distanciaPercorrida = distanciaPercorrida;
    }

    public double getDistanciaPercorrida(){
        return distanciaPercorrida;
    }

    @Override
    public String toString() {
        return String.format("Nome da rua: %s | Distância percorrida: %d", nomeRua, distanciaPercorrida);
    }
}
