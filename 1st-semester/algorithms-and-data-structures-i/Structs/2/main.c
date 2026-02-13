#include <stdio.h>

/*Uma pessoa cadastrou um conjunto de 15 registros contendo o nome da loja, telefone e preço
de um eletrodoméstico. Desenvolver um programa que permita exibir qual foi a média dos
preços cadastrados e uma relação contendo o nome e o telefone das lojas cujo preço estava
abaixo da média.*/

typedef struct store{
    char name [20];
    int phone;
    float price;
}store;

void regist (store stores [15]){
    int counter;
    do{
        printf ("Quantas lojas deseja cadastrar?\n");
        scanf ("%d", &counter);
        getchar();
    }while (counter < 1);
    for (int i = 0; i < counter; i++){
        printf ("Digite o nome da loja:\n");
        fgets (stores[i].name, sizeof(stores[i].name),stdin);
        stores[i].name[strcspn(stores[i].name, "\n")] = '\0';
        printf ("Digite o telefone:\n");
        scanf ("%d", &stores[i].phone);
        getchar ();
        printf ("Digite o preço do eletrodoméstico:\n");
        scanf ("%f", &stores[i].price);
        getchar ();
    }
}

float CalcAverage (store stores [15], int count){
    float average =0, averageSum = 0;
    for (int i = 0; i < count; i++){
        averageSum += stores[i].price;
    }
    average = averageSum / count;
    return average;
}

void printBlAv (store stores [15], int count, float average){
    printf ("A média foi: %.2f\n", average);
    printf ("Lojas abaixo da média:\n");
    for (int i = 0; i < count; i++){
        if (stores[i].price < average){
            printf ("%s %d\n", stores[i].name, stores[i].phone);
        }
    }
}

int main (){
    store stores [15];
    int count = 3;
    float average = 0;
    printf ("Cadastre as lojas:");
    regist (stores);
    printBlAv (stores, count, CalcAverage (stores, count));
    return 0;
}