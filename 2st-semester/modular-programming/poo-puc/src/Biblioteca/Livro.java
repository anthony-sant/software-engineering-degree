package Biblioteca;
import java.util.List;
import java.util.ArrayList;

public class Livro {
    public static final double NOTA_MAXIMA = 5;
    private final String nome;
    private final int numPaginas;
    private final String autoria;
    private List<Double> avaliacoes = new ArrayList<>();

    public String getNome(){
        return nome;
    }

    public String getAutoria(){
        return autoria;
    }

    public Livro(String nome, int numPaginas, String autoria){
        this.nome = nome;
        this.numPaginas = numPaginas;
        this.autoria = autoria;
    }

    public void registrarAvaliacao(double nota){
        if(nota <= NOTA_MAXIMA && nota >= 0){
            avaliacoes.add(nota);
        }else{
            throw new IllegalArgumentException("Nota Invalida!!");
        }
    }

    public double mediaAvaliacoes(){
        double soma = 0;
        for (Double nota : avaliacoes) {
            soma += nota;
        }
        return soma/avaliacoes.size();
    }
    public String estimativaTempoTotal(int horas, int minutos){
        int horasTotais = 0;
        double minutosTotais = minutos * numPaginas;
        if(minutosTotais / 60 > 59){
            double minutoEmHora = minutosTotais/60;
            horasTotais = (int)(minutoEmHora);
            minutosTotais = (minutoEmHora - horasTotais)*60;
        }
        horasTotais += horas * numPaginas;
        return String.format("%d:%02d", (int)horasTotais, (int)minutosTotais);
    }


}
