#include <stdio.h>
int main (){
    int publico, i=1;
    do {
        printf("Qual o público da partida %d? \n", i);
        scanf("%d", &publico);
            if (publico <= 1000){
                printf("Público baixo. \n");
            } else if (publico <= 10000){
                printf("Público médio. \n");
            } else {
                printf("Público bom. \n");
            }
        i++;       
    } while (i!=11);
    
return 0;  
}