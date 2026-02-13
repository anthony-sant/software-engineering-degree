#include <stdio.h>

int somaN (int N){
    if (N==0) return 0;
    return N + somaN (N-1);
}

int main (){
    int num;
    do{
        printf ("Digite um número inteiro positivo\n");
        scanf ("%d", &num);
    }while (num<=0);
    printf ("A soma é: %d", somaN (num));
return 0;
}