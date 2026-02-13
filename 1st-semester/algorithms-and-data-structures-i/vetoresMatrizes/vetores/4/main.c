#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int randNum (){
    return (rand() % 201) - 100;
}

void preencheValores (int *arr, int length){
    for (int i = 0; i < length; i++){
        arr [i] = randNum ();
    }
}

void copiaNegativos (int *arr, int *arrNegative, int length, int *counter){
    int negIndex = 0;
    for (int i = 0; i < length; i++){
        if (arr [i] < 0){
            arrNegative[negIndex] = arr[i];
            negIndex++;
            (*counter)++;
        }
    }
}
 int main (){
    srand(time(NULL));
    int arr [10];
    int arrNegative [10] = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    int length = 10, counter = 0;
    preencheValores (arr, length);
    copiaNegativos (arr, arrNegative, length, &counter);
    printf ("Array A:\n");
    for (int i = 0; i < length; i++){
        printf ("%d\n", arr [i]);
    }
    printf ("Array B:\n");
    if (counter > 0){
    for (int i = 0; i < counter; i++){
        printf ("%d\n", arrNegative [i]);
    }
    }else {
        printf ("Não há números negativos");
    }
    return 0;
}