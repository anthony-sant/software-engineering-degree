#include <stdio.h>
int main (){
    int numero, cubo;
    do {
        printf("Digite um número: \n");
        scanf("%d", &numero);
        cubo = numero * numero * numero;
        printf("O cubo de %d é %d \n", numero, cubo);
    } while (0!=numero%7);
return 0;
}