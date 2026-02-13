#include <stdio.h>

void serieHarmonicaAlternada (int N){
    int operador=1;
    double S=0.0;
    
    for (int i = 1; i<=N; i++){
        S += operador * (1.0/i);
        operador = -operador;
        printf("Termo %d:\t %.10f \n", i, S);
    }
}

int main (){
    int N;
    do{
        printf("Digite um valor n inteiro e positivo: \n");
        scanf("%d", &N);
    }while (N<=0);
        serieHarmonicaAlternada (N);

return 0;  
}