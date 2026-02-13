#include <stdio.h>
long long fatorial(int N){
    long long f=1;
    for (int i = 1; i<=N; i++){
        f=f*i;
    }
return f;
}

int main (){
    int N;
    double E=1.0;
    printf("Digite um valor inteiro e positivo: \n");
    scanf ("%d", &N);
    if (N<1){
        printf ("Valor inválido!");
    }else {
        for (int i = 1; i <= N; i++){
            E=E+1.0/fatorial(i);
        }
    }
    printf ("O valor de E é: %.6lf", E);

return 0;  
}