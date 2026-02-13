#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int randNum (){
    return rand() % 100;
}

 void fill (int matrix [4][4]){
    for (int i = 0; i < 4; i++){
        for (int j = 0; j < 4; j++){
            matrix [i][j] = randNum ();
        }
        
    }
}

void diagonal (int matrix [4][4], int *arr){
    for (int i = 0; i < 4; i++){
        arr [i] = matrix [i][i];
    }
}

int sum (int matrix[4][4]){
    int total = 0;
        for (int i = 0; i < 4; i++){
            for (int j = 0; j < i; j++){
                total += matrix [i][j];
            }
        }
    return total;
}

int main (){
    srand(time(NULL));
    int matrix [4][4];
    int arr [4];
    fill (matrix);
    diagonal (matrix, arr);
    printf ("A soma dos elementos abaixo da diagonal principal é: %d\n", sum(matrix));
    printf ("A diagonal principal é formada pelos números:\n");
    for (int i = 0; i < 4; i++){
        printf ("%4d", arr[i]);
    }
    
}