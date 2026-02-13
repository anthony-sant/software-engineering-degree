#include <stdio.h>
#include <stdlib.h>
#include <string.h>

/*Construir um programa que:
a) cadastre todos os volumes de cada uma das áreas em três vetores distintos
b) permita ao usuário fazer consulta às informações cadastradas fornecendo o código de
catalogação e a área.
Existindo tal livro as informações são exibidas, caso contrário enviar mensagem de aviso. A
consulta se repete até que o usuário digite código finalizador X*/

typedef struct book{
    int code;
    char donate;
    char workName [40];
    char authorName [40];
    char pub [20];
    char area [20];
}book;

int regist (book books [500], int area, int *counter){
    do{
        printf ("Quantos livros deseja cadastrar?\n");
        scanf ("%d", &counter[area]);
        getchar();
    }while (counter [area] < 1);
    for (int i = 0; i < counter [area]; i++){
        books[i].code = rand() % 900000;
        printf ("Digite o nome do livro:\n");
        fgets (books[i].workName, sizeof(books[i].workName),stdin);
        books[i].workName[strcspn(books[i].workName, "\n")] = '\0';
        printf ("Digite o nome do autor:\n");
        fgets (books[i].authorName, sizeof(books[i].authorName),stdin);
        books[i].authorName[strcspn(books[i].authorName, "\n")] = '\0';
        printf ("Foi doado? (s/n)\n");
        scanf (" %c", &books[i].donate);
        getchar();
        printf ("Digite o nome da editora:\n");
        scanf (" %s", &books[i].pub);
        getchar();
        printf ("Digite a área:\n");
        scanf (" %s", &books[i].area);
        getchar();
        printf ("*************\n");
        printf (" %s\n  Código:%d\n", books[i].workName, books[i].code);
        printf ("*************\n");
    }
    return counter [area];
}

void search (book books [15], int counter){
    int code;
    printf ("Digite o código:\n");
    scanf ("%d", &code);
        for (int i = 0; i < counter; i++){
            if (books[i].code == code){
                printf ("Nome: %s\n", books[i].workName);
                printf ("Autor: %s\n", books[i].authorName);
                printf ("Editora: %s\n", books[i].pub);
                printf ("Foi doado? %c\n", books[i].donate);
                return;
            }
        }
        printf ("Código inválido!\n");
}

void searchSwich (book *booksArea [3], int counter [3], char area){
    switch (area){
    case 'E':
        search (booksArea [0], counter [0]);
        break;
    case 'H':
        search (booksArea [1], counter [1]);
        break;
    case 'B':
        search (booksArea [2], counter [2]);
        break;
    }
}

int main (){
    srand(time(NULL));
    book exatas [500], humanas [500], biologicas [500];
    book *areas[3] = {exatas, humanas, biologicas};
    char area;
    int counter [3] = {0, 0, 0};
    do{
        printf ("----Cadastro de livro----\n");
        printf ("Qual a área do livro? (E - Exatas, H - Humanas, B - Biológicas)\n");
        printf ("Digite X para sair do cadastro\n");
        scanf (" %c", &area);
        if (area == 'E'){
            counter [0] = regist (exatas, 0, &counter [0]);
        }else if (area == 'H'){
            counter [1] = regist (humanas, 1, &counter [1]);
        }else if (area == 'B'){
            counter [2] = regist (biologicas, 2, &counter [2]);
        }
    }while (area != 'X');
    do{
        printf ("----Pesquisa----\n");
        printf ("Qual a área do livro? (E - Exatas, H - Humanas, B - Biológicas)\n");
        printf ("Digite X para sair da pesquisa\n");
        scanf (" %c", &area);
        searchSwich (areas, counter, area);
    }while (area != 'X');
    return 0;
}

