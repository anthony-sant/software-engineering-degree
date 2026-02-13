package Escola;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public abstract class Aluno {
    public static final double NOTA_ATV_AVALIATIVA = 10;
    private final String matricula;
    private String nome;
    protected double notaFinal;
    private List<Double> notas = new ArrayList<>();

    public Aluno (String nome){
        this.nome = nome;
        this.matricula = geradorMatricula();

    }

    public String getNome(){
        return nome;
    }

    public String getMatricula(){
        return matricula;
    }

    public double getNotaFinal(){
        return notaFinal;
    }

    private String geradorMatricula(){
        Random rand = new Random();
        return String.valueOf(rand.nextInt(90000) + 10000);
    }

    public abstract String situacao();

    public void registrarNota(double nota){
        if (nota <= NOTA_ATV_AVALIATIVA && nota >= 0){
            notas.add(nota);
        }else{
            throw new IllegalArgumentException("Nota inválida!");
        }
    }

    public double calcularNotaFinal(){
        double soma = 0;
        for (Double nota : notas) {
            soma += nota;
        }
        notaFinal = soma / notas.size();
        return notaFinal;
    }
    
}
