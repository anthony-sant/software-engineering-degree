package Veiculo;

public abstract class Carro {
    //public static final int LIMITE_VELOCIDADE = 120;
    private final String placa;
    private int velocidadeAtual;

    public Carro (String placa){
        this.placa = placa;
        this.velocidadeAtual = 0;
    }

    protected abstract int getLimiteVelocidade();


    public int getVelocidadeAtual(){
        return velocidadeAtual;
    }

    public String getPlaca(){
        return placa;
    }

    public void acelerar (int aceleracao){
        if(aceleracao > 0){
            if(aceleracao + velocidadeAtual > getLimiteVelocidade()){
                velocidadeAtual = getLimiteVelocidade();
            }else {
                velocidadeAtual += aceleracao;
            }
        }else{
            throw new IllegalArgumentException("Aceleração inválida!!");
        }
    }

    public void frear (int desaceleracao){
        if(desaceleracao > 0){
            if(velocidadeAtual - desaceleracao < 0){
                velocidadeAtual = 0;
            }else {
                velocidadeAtual -= desaceleracao;
            }
        }else{
            throw new IllegalArgumentException("Desaceleração inválida!!");
        }
    }
}
