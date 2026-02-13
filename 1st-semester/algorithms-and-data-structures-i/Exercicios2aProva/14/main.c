#include <stdio.h>
#include <ctype.h>

int main (){
    char string [100];
    int numVog=0, numCons=0;
    char *p;
    printf ("Insira uma palavra: ");
    fgets (string, sizeof (string), stdin);
    for (p = string; *p != '\0'; p++){
        if (isalpha(*p)){
            char letra = tolower (*p);
            if (letra == 'a' || letra == 'e' ||letra == 'i' ||letra == 'o' ||letra == 'u'){
                numVog++;
            }else{
                numCons++;
            }
        }
    }
    printf("Número de vogais: %d\n", numVog);
    printf("Número de consoantes: %d", numCons);
    return 0;
}