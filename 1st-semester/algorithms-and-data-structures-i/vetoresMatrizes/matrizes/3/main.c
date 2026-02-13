#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int randNum (){
    return rand() % 100;
}

 void fill (int matrix [4][6]){
    for (int i = 0; i < 4; i++){
        for (int j = 0; j < 6; j++){
            matrix [i][j] = randNum ();
        }
        
    }
}

void sum (int matrixA [4][6], int matrixB [4][6], int matrixS [4][6]){
    for (int i = 0; i < 4; i++){
        for (int j = 0; j < 6; j++){
            matrixS [i][j] = matrixA [i][j] + matrixB [i][j];
        }
    }
}

void diff (int matrixA [4][6], int matrixB [4][6], int matrixD [4][6]){
    for (int i = 0; i < 4; i++){
        for (int j = 0; j < 6; j++){
            matrixD [i][j] = matrixA [i][j] - matrixB [i][j];
        }
    }
}

int main (){
    srand(time(NULL));
    int matrixA [4][6], matrixB [4][6], matrixS [4][6], matrixD [4][6];
    fill (matrixA);
    fill (matrixB);
    sum (matrixA, matrixB, matrixS);
    printf ("Soma de A e B:\n");
    for (int i = 0; i < 4; i++){
        for (int j = 0; j < 4; j++){
            printf ("%4d", matrixS [i][j]);
        }
    printf ("\n");
    }
    diff (matrixA, matrixB, matrixD);
    printf ("Diferença de A e B:\n");
    for (int i = 0; i < 4; i++){
        for (int j = 0; j < 4; j++){
            printf ("%4d", matrixD [i][j]);
        }
        printf ("\n");
    }
    return 0;
}
