#include <stdio.h>
#include <stdlib.h>

int main (){
    int n, maior;
    printf("Insira o número total de elementos (1 a 100): ");
    scanf ("%d", &n);
    int *vetor = (int *) malloc(n * sizeof(int));
    if (vetor == NULL) {
        printf("Erro de alocação!\n");
        return 1;
    }
    for (int i = 0; i < n; i++){
        printf ("Número %d: ", i+1);
        scanf (" %d", &vetor[i]);
    }
    maior = vetor [0];
    for (int i = 1; i < n; i++){
        if (vetor[i] > maior){
            maior = vetor[i];
        }
    }
    printf("O maior elemento é: %d", maior);
    free (vetor);
    return 0;
    
}