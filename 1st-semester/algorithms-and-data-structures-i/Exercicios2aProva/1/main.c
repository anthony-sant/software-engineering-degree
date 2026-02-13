#include <stdio.h>

int main (){
    int A = 0, B = 0;
    int *AP, *BP;
    AP = &A;
    BP = &B;
    printf ("Digite 2 números:");
    scanf("%d", &A);
    scanf("%d", &B);
    if (*AP > *BP){
        printf ("O maior número é: %d", *AP);
    }else{
        printf ("O maior número é: %d", *BP);
    }
    return 0;
}