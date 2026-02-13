#include <stdio.h>
int main (){
    int valor, tresEnove=0, dois=0, cinco=0, i=0;
    printf ("Digite 10 números:\n");
    do{
        scanf ("%d", &valor);
        if (valor%9==0 && valor%3==0 || valor%2==0 || valor%5==0){
            if (valor%9==0 && valor%3==0){
                tresEnove++;
            }
            if (valor%2==0){
                dois++;
            }
            if (valor%5==0){
                cinco++;
            }
        }else{
            printf ("Número não é divisível pelos valores");
        }
        i++;
    }while (i!=10);
    printf ("Há %d números divisíveis por nove e três, %d números divisíveis por dois e %d números divisíveis por cinco", tresEnove, dois, cinco);
return 0;  
}