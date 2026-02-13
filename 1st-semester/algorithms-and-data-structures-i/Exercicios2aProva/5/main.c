#include <stdio.h>


int main (){
    int intenger =0;
    float real =0;
    char caractere ='A';
    
    int *PtrInt = &intenger;
    float *PtrReal = &real;
    char *PtrCaractere = &caractere;

    printf("ENDEREÇO DE INT=%p\n", (void *)&intenger);
    printf("ENDEREÇO DE REAL=%p\n", (void *)&real);
    printf("ENDEREÇO DE CARACTERE=%p\n", (void *)&caractere);
    printf("ENDEREÇO DE PTRINT=%p\n", (void *)&PtrInt);
    printf("ENDEREÇO DE PTRREAL=%p\n", (void *)&PtrReal);
    printf("ENDEREÇO DE PTRCARACTERE=%p\n", (void *)&PtrCaractere);

    printf("INT=%d\n", intenger);
    printf("REAL=%.2f\n", real);
    printf("CARACTERE=%c\n", caractere);
    printf("PTRINT=%p\n", (void *)PtrInt);
    printf("PTRREAL=%p\n", (void *)PtrReal);
    printf("PTRCARACTERE=%p\n", (void *)PtrCaractere);

    printf("Digite um novo Int:\n");
    scanf("%d", &intenger);
    printf("Digite um novo real:\n");
    scanf("%f", &real);
    printf("Digite um novo char:\n");
    scanf(" %c", &caractere);

    printf("ENDEREÇO DE INT=%p\n", (void *)&intenger);
    printf("ENDEREÇO DE REAL=%p\n", (void *)&real);
    printf("ENDEREÇO DE CARACTERE=%p\n", (void *)&caractere);
    printf("ENDEREÇO DE PTRINT=%p\n", (void *)&PtrInt);
    printf("ENDEREÇO DE PTRREAL=%p\n", (void *)&PtrReal);
    printf("ENDEREÇO DE PTRCARACTERE=%p\n", (void *)&PtrCaractere);

    printf("INT=%d\n", intenger);
    printf("REAL=%4.f\n", real);
    printf("CARACTERE=%c\n", caractere);
    printf("PTRINT=%p\n", (void *)PtrInt);
    printf("PTRREAL=%p\n", (void *)PtrReal);
    printf("PTRCARACTERE=%p\n", (void *)PtrCaractere);
    return 0;
}