package Veiculo;

public class Passeio extends Carro {
    public static final int LIMITE_VELOCIDADE = 120;


    public Passeio(String placa){
        super(placa);
    }
    
    @Override
    protected int getLimiteVelocidade(){
        return LIMITE_VELOCIDADE;
    }
}
