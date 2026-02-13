#include <stdio.h>

int troca (int *Pnum1, int *Pnum2, int *Pnum3){
    int temp;
    
    if (*Pnum1 < *Pnum2){
        temp = *Pnum2;
        *Pnum2 = *Pnum1;
        *Pnum1 = temp;
    }
    if (*Pnum1 < *Pnum3){
        temp = *Pnum3;
        *Pnum3 = *Pnum1;
        *Pnum1 = temp;
    }
    if (*Pnum2 < *Pnum3){
        temp = *Pnum3;
        *Pnum3 = *Pnum2;
        *Pnum2 = temp;
    }
    if (*Pnum1 == *Pnum2 && *Pnum2 == *Pnum3){
        return 1;
    }else{
    return 0;
    }

}

int main(){
    int num1, num2, num3, iguais;
    int *Pnum1 = &num1, *Pnum2 = &num2, *Pnum3 = &num3;
    printf ("Digite 3 numeros\n");
    scanf ("%d", &num1);
    scanf ("%d", &num2);
    scanf ("%d", &num3);
    iguais = troca (&num1, &num2, &num3);
    printf ("Valores ordenados: %d %d %d\n", *Pnum1,*Pnum2, *Pnum3);
    if (iguais){
        printf ("Os números são iguais");
    }else {
        printf ("Os números são diferentes");            
    }
    return 0;
}