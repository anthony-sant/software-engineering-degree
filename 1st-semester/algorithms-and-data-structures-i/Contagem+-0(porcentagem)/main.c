#include <stdio.h>
int main (){
    int valor;
    float percentual1, percentual2, percentual3, negativo=0, positivo=0, zero=0, i=0, total;
    printf ("Digite 20 valores:\n");
    do{
        scanf ("%d", &valor);
        if (valor<0){
            negativo++;
            i++;
        }
        else if (valor>0){
            positivo++;
            i++;
        }
        else if (valor==0){
            zero++;
            i++;
        }
    }
        while (i!=20);
    total = negativo + positivo + zero;
    percentual1 = (negativo/total)*100;
    percentual2 = (positivo/total)*100;
    percentual3 = (zero/total)*100;
    printf ("%.2f%% dos números é negativo, %.2f%% dos números é positivo e %.2f%% dos números é zero", percentual1, percentual2, percentual3);
return 0;  
}