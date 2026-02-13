package Calendario;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data (int dia, int mes, int ano){
        if (dataInvalida(dia, mes, ano)){
            throw new IllegalArgumentException("Data inválida!");
        }
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public int getDia(){
        return dia;
    }

    public int getMes(){
        return mes;
    }

    public int getAno(){
        return ano;
    }

    private boolean dataInvalida(int dia, int mes, int ano){
        if (dia > numDias(mes, ano) || dia < 1){
            return true;
        }else{
            return false;
        }
    }

    private boolean anoBissexto(int ano){
        if((ano%4 == 0 && ano%100 != 0) || ano%400 == 0){
            return true;
        }else{
            return false;
        }
    }
    
    public int numDias(int mes, int ano){
        switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12: 
                return 31;
            case 2:
                if(anoBissexto(ano)){
                    return 29;
                }else{
                    return 28;
                }
            case 4, 6, 9, 11:
                return 30;
            default: throw new IllegalArgumentException("Mês inválido");
        }
    }

    public Data somarData(int diaSomado){
        int novoDia = this.dia , novoMes = this.mes, novoAno = this.ano;
        novoDia +=  diaSomado;
        while (novoDia > numDias(novoMes, novoAno)){
            novoDia = novoDia - numDias(novoMes, novoAno);
            if (novoMes < 12){
                novoMes++;
            }else{
                novoAno++;
                novoMes = 1;
            }
            }
        return new Data(novoDia, novoMes, novoAno);
    }

    public int diferencaDias (Data outra){
        int dataAtual = converterDataEmDias();
        int dataOutra = outra.converterDataEmDias();
        return Math.abs(dataAtual - dataOutra);

    }

    public boolean dataAfrente (Data outra) {
        int diasAtual = converterDataEmDias();
        int diasOutra = outra.converterDataEmDias();
        return diasAtual > diasOutra;
    }

    private int converterDataEmDias (){
        int diasMes = 0;
        for (int i = 0; i < mes-1; i++) {
            diasMes += numDias(i+1, ano);
        }
        return (ano * 365) + bissextosAteAno(ano) + diasMes + dia;
    }

    private int bissextosAteAno (int ano){
        int y = ano - 1;
        return (y / 4) - (y / 100) + (y /400);
    }

    @Override
    public String toString(){
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }

}
