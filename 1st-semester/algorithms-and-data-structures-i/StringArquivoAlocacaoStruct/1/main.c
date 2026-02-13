#include <stdio.h>
#include <stdlib.h>

int count (int i, FILE *text){
    char word [100];
    if (text == NULL) {
    printf("Erro ao abrir o arquivo\n");
    return 1;
}
    while ((fscanf (text, "%s",word)) == 1){
        i++;
    }
    return i;
}   

int main (){
    FILE *text;
    text = fopen("C:\\Users\\Anthony\\Documents\\PraticasAED1\\StringArquivoAlocacaoStruct\\1\\text.txt", "r");
    int i = 0;
    printf ("Número de palavras do arquivo: ");
    printf ("%d", count (i, text));
    fclose (text);
    return 0;
}