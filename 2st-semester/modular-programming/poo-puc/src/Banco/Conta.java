package Banco;

import java.util.Random;

public abstract class Conta {
    //public static final double TAXA_JUROS = 0.03;
    private final String cpf;
    private final String numConta;
    private String nome;
    //private double limite;
    //private double credito = limite;
    protected double saldo;
    //private boolean taxaPendente = false;

    public Conta(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;
        numConta = gerarNumConta();
    }

    public String getNome(){
        return nome;
    }
    public String getCpf(){
        return cpf;
    }
    /*public double getLimite(){
        return limite;
    }*/
    /*public void setLimite(double limite){
        this.limite = credito = limite;
    }*/
    public String getNumConta(){
        return numConta;
    }
    public double getSaldo(){
        return saldo;
    }
    /*public boolean getTaxaPendente(){
        return taxaPendente;
    }*/
    /*public double getCredito (){
        return credito;
    }*/

    /*private void ajustarCredito(double valor){
        double creditoEmDivida = (limite - credito);
        if (valor < creditoEmDivida){
            credito += valor;
        } else {
            credito = limite;
        }
    }*/

    private String gerarNumConta(){
        Random rand = new Random();
        return String.valueOf(rand.nextInt(90000) + 10000);
    }

    abstract boolean saque (double valor);
    /*public boolean saque (double valor){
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
    }*/

    abstract boolean deposito (double valor);
    /*public boolean deposito (double valor){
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
    }*/

    
    @Override
    public String toString() {
        return String.format("Conta{numero=%s, nome=%s, saldo=%.2f, credito=%.2f}", numConta, nome, saldo);
    }


}
