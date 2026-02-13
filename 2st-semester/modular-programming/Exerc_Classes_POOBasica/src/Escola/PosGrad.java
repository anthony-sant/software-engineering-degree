package Escola;

public class PosGrad extends Aluno {
    private boolean temMonografia = false;

    public PosGrad(String nome){
        super(nome);
    }

    public void setTemMonografia(boolean temMonografia){
        this.temMonografia = temMonografia;
    }

    public boolean getTemMonografia(){
        return temMonografia;
    }

    @Override
    public String situacao(){
        if(getNotaFinal() >= 7 && temMonografia){
            return "Aprovado";
        }else{
            return "Reprovado";
        }
    }
}
