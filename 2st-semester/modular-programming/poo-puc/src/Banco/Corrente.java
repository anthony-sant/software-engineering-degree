package Banco;

public class Corrente extends Conta{
    public static final double TAXA_JUROS = 0.03;
    private double limite = 0.0;
    private double credito = limite;
    private boolean taxaPendente = false;

    public Corrente (String nome, String cpf){
        super(nome, cpf);
    }

    public double getLimite(){
        return limite;
    }

    public void setLimite(double limite){
        this.limite = credito = limite;
    }

    public boolean getTaxaPendente(){
        return taxaPendente;
    }

    public double getCredito (){
        return credito;
    }

    private void ajustarCredito(double valor){
        double creditoEmDivida = (limite - credito);
        if (valor < creditoEmDivida){
            credito += valor;
        } else {
            credito = limite;
        }
    }
    @Override
    public boolean saque (double valor){
        if(valor <= (saldo + credito)){
            if(valor > saldo){
                credito += (saldo - valor);
                taxaPendente = true;
            }
            saldo = saldo - valor;
            return true;
        }else{
            return false;
        }
    }
    @Override
    public boolean deposito (double valor){
        double taxa = 0;
        if (valor > 0){
            if(saldo < 0 && taxaPendente){
                double saldoDevedor = saldo * (-1);
                taxa = (saldoDevedor * TAXA_JUROS);
                saldo += (valor - taxa);
                if(taxa <= valor){
                    taxaPendente = false;
                }
            }else{
                saldo += valor;
            }
            ajustarCredito(valor);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public String toString() {
        return String.format("Conta{numero=%s, nome=%s, saldo=%.2f, credito=%.2f}", getNumConta(), getNome(), saldo, credito);
    }
}
