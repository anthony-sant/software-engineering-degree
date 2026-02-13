#include<stdio.h>

int numFunction () {
    static int num = 0;
    while (1) {
        if (num % 6 != 0 && num % 10 != 6){
            return num++;
        }
        num++;
    }
}

void fill (int *vet){
    for (int i = 0; i < 100; i++){
        vet [i] = numFunction ();
    }
    
}
 
int main (){
    int vet [100];
    printf ("100 primeiros números naturais que não são múltiplos de 6 e que não terminam com 6:\n");
    fill (vet);
    for (int i = 0; i < 100; i++){
        printf ("%d\n", vet [i]);
    }
return 0;
}