package Banco;

public class Poupanca extends Conta {
    private static final double REND_MAX = 0.0085;
    private static final double REND_MIN = 0.0015;

    public Poupanca (String nome, String cpf){
        super(nome, cpf);
    }

    public double gerarRendimento(){
        return REND_MIN + Math.random() * (REND_MAX - REND_MIN);
    }

    public double simularRendimento(double valor){
        double resultado = (valor * gerarRendimento()) + valor;
        return resultado;
    }

    public void atualizarSaldo(){
        saldo = simularRendimento(saldo);
    }

    @Override
    public boolean saque(double valor){
        if (valor <= saldo && valor > 0){
            saldo -= valor;
            return true;
        }else{
            return false;
        }
    }

    @Override
    public boolean deposito(double valor){
        if (valor > 0){
            saldo += valor;
            return true;
        }else{
            return false;
        }
    }
}
