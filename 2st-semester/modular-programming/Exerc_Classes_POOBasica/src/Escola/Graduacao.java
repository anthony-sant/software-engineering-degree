package Escola;

public class Graduacao extends Aluno {
    
    public Graduacao (String nome){
        super(nome);
    }

    public double calcularNotaFinalReavaliacao(double reavaliacao){
        notaFinal = (notaFinal + reavaliacao) / 2;
        return notaFinal;
    }

    @Override
    public String situacao(){
        if(getNotaFinal() >= 6 ){
            return "Aprovado";
        }else if (getNotaFinal() >= 4){
            return "Reavaliação";
        }else{
            return "Reprovado";
        }
    }
}
