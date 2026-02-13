#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int randNum (){
    return rand() % 100;
}

void fill (int *arr){
    for (int i = 0; i < 5; i++){
        arr [i] = randNum ();
    }
}
 
int small (int *arr, int *smallPosition){
    int smallest = arr [0];
    for (int i = 1; i < 5; i++){
        if (smallest > arr [i]){
            smallest = arr [i];
            *smallPosition = i;
        }
    }
    return smallest;
}

void swap (int *arr, int *smallPosition){
    int num;
    num = arr [0];
    arr [0] = arr [*smallPosition];
    arr [*smallPosition] = num;
}

int main (){
    srand(time(0));
    int arr [5];
    int smallPosition;
    fill (arr);
    printf ("Números do array iniciais:\n");
    for (int i = 0; i < 5; i++){
        printf ("%d\n", arr [i]);
    }
    small (arr, &smallPosition);
    swap (arr, &smallPosition);
    printf ("Números do array finais:\n");
    for (int i = 0; i < 5; i++){
        printf ("%d\n", arr [i]);
    }
    return 0;
}