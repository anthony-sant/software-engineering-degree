#include <stdio.h>
int main (){
    int a=0, b=0;
    int produto=0;
    printf ("Digite dois fatores:\n");
    scanf ("%d", &a);
    scanf ("%d", &b);
    for (int i=0; i < b; i++){
        produto=produto+a;
    }
    printf ("O produto de A e B é: %d", produto);
return 0;  
}