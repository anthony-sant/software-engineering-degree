#include <stdio.h>
int main (){
    int i=0, peso=0, maior=0, referencia=60, quantidade=0;
    float soma=0, media;
    printf("Digite os pesos: \n");
    for (i; i < 30; i++){
        scanf("%d", &peso);
        if (peso>referencia){
            soma = soma + peso ;
            quantidade++;
        }
        if (peso > maior){
            maior = peso;
        }
    }
    if (quantidade > 0){
    media = soma / quantidade;
    } else {
        media = 0;
    }
    printf("A média dos pesos maiores que 60kg é: %.2f \n", media);
    printf("O maior peso é: %d", maior);
return 0;  
}