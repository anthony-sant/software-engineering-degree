#include <stdio.h>
#include <stdlib.h>


void ordenar (int v[], int n){
    for (int i = 0; i < n - 1; i++){
        for (int j = 0; j < n - 1 - i; j++){
            if (v[j] > v [j + 1]){
                int temp = v[j];
                v[j] = v [j + 1];
                v[j + 1] = temp;
            }
        }
    }
}

int main (){
    int n;
    printf ("Insira o número de elementos do vetor: ");
    scanf ("%d", &n);
    int vetor [n];
    printf("Insira %d elementos no vetor: ", n);
    for (int i=0; i < n; i++){
        vetor[i]= rand()%100;
    }
    ordenar (&vetor, n);
    printf ("Elementos após ordenação:");
    for (int i=0; i < n; i++){
        printf("Elemento - %d: %d\n", i+1, vetor [i]);
    }
    return 0;
}