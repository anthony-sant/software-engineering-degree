#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int randNum (){
    return rand() % 100;
}

 void fill (int matrix [5][5]){
    for (int i = 0; i < 5; i++){
        for (int j = 0; j < 5; j++){
            matrix [i][j] = randNum ();
        }
        
    }
}

void prodDiagonalP (int matrix [5][5], int *prodDP){
    *prodDP = matrix [0][0];
    for (int i = 1; i < 5; i++){
        *prodDP *= matrix [i][i];
    }
}

void diffDiagonalS (int matrix [5][5], int *diffDS){
    int x = 3;
    int y = 1;
    *diffDS = matrix [0][4];
    do {
        *diffDS -= matrix [y][x];
        x--;
        y++;
    } while (x > -1 && y < 5);
}

void sumRow (int matrix [5][5], int *sumR, int *row){
    for (int i = 0; i < 5; i++){
        *sumR += matrix [*row][i];
    }
}

void sumColumn (int matrix [5][5], int *sumC, int *column){
    for (int i = 0; i < 5; i++){
        *sumC += matrix [i][*column];
    }
}

void sumAll (int matrix [5][5], int *sumA){
    for (int i = 0; i < 5; i++){
        for (int j = 0; j < 5; j++){
            *sumA += matrix [i][j];
        }
    }
}
 
int main (){
    srand(time(NULL));
    int matrix [5][5], prodDP = 1, diffDS = 0, sumR = 0, sumA = 0, sumC = 0;
    fill (matrix);
    int row = 4;
    sumRow (matrix, &sumR, &row);
    printf ("A soma dos elementos da linha 4 de M: %d\n", sumR);
    int column = 2;
    sumColumn (matrix, &sumC, &column);
    printf ("A soma dos elementos da coluna 2 de M: %d\n", sumC);
    prodDiagonalP (matrix, &prodDP);
    printf ("O produto dos elementos da diagonal principal: %d\n", prodDP);
    diffDiagonalS (matrix, &diffDS);
    printf ("A diferença dos elementos da diagonal secundária: %d\n", diffDS);
    sumAll (matrix, &sumA);
    printf ("A soma de todos os elementos da matriz: %d\n", sumA);
    return 0;
}