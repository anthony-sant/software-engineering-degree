#include <stdio.h>

int soma (int N){
    int contador=0, plus=0, i=0;
    do {
        if (i%2==0 && i%7!=0){
            plus = plus + i;
            contador++;
        }
        i++;
    }while (N != contador);
return plus;
}

int main(){
    int num=0;
    do{
    printf ("Digite um número inteiro positivo:\n");
    scanf ("%d", &num);
    }
    while (num<0);
    printf ("A soma dos %d primeiros numeros pares não múltiplos de 7 é: %d\n", num, soma (num));
return 0;
}