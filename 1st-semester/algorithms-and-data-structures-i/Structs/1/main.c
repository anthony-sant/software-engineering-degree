#include <stdio.h>

typedef struct birthday{
    char name [150];
    int day;
    int month;
}birthday;

void regist (birthday group [20]){
    int counter;
    do{
        printf ("Quantos usuários deseja cadastrar?");
        scanf ("%d", &counter);
        getchar();
    }while (counter < 1);
    for (int i = 0; i < counter; i++){
        printf ("Digite o nome:\n");
        fgets (group[i].name, sizeof(group[i].name),stdin);
        group[i].name[strcspn(group[i].name, "\n")] = '\0';
        printf ("Digite o dia:\n");
        scanf ("%d", &group[i].day);
        printf ("Digite o mês:\n");
        scanf ("%d", &group[i].month);
        getchar ();
    }
}

void print (birthday group [20]){

}

int main (){
    birthday group [20];
    regist(group);
    

}

