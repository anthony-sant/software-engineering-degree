#include <stdio.h>

int contagem (int N){
    int alg=0;
    do {
        N = N/10;
        alg++;

    }while (N>0);
return alg;
}
int main (){
    int num;
    do{
        printf ("Digite um número:\n");
        scanf ("%d", &num);
    }while (num<0);
    printf ("O número %d tem %d algarismo(s).", num, contagem (num));
return 0;
}