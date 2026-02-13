#include <stdio.h>
int main (){
    int valor, negativo=0, positivo=0, zero=0, i=0;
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
    printf ("Há %d número(s) negativo(s), %d número(s) positivo(s) e %d zero(s).", negativo, positivo, zero);
return 0;  
}