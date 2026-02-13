#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int randNum (){
    return rand() % 100;
}

void fill (int *arr){
    for (int i = 0; i < 10; i++){
        arr [i] = randNum ();
    }
}

void differ (int *arrA, int *arrB){
    for (int i = 0; i < 10; i++){
        if (arrA [i] == arrB [i]){
            arrB [i] = randNum ();
            i = -1;
        }
    }
}

void calc (int *arrA, int *arrB, int *arrC){
    for (int i = 0; i < 10; i++){
        arrC[i] = arrA [i] - arrB [i];
    }
}

int main (){
    srand(time(NULL));
    int arrA [10], arrB [10], arrC [10];
    fill (arrA);
    fill (arrB);
    differ (arrA, arrB);
    calc (arrA, arrB, arrC);
    printf ("Diferença entre cada um dos elementos:\n");
    for (int i = 0; i < 10; i++){
        printf ("%d\n", arrC [i]);
    }
}