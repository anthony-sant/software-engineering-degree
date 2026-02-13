#include <stdio.h>

float media (float x, float y){
    return x / y;
}

float percent (float x, float y){
    return (x / y) * 100;
}
float somaTotal (float somaFinal, int valorAtual){
    return somaFinal + valorAtual;
}

int main (){
int salario=0, filhos=0, pobre=0, maior=0,  participantes=0;
float somaSalario=0, somaFilhos=0;
    while (salario>=0) {
        printf ("A prefeitura deseja fazer uma pesquisa entre seus habitantes.\n");
        printf ("Qual o seu salário?\n");
        scanf ("%d", &salario);
        if (salario>=0){
        printf ("Quantos filhos você tem?\n");
        scanf ("%d", &filhos);
        if (salario<=1000){
            pobre++;
        }
        if (salario>maior){
            maior = salario;
        }
        participantes++;
        somaSalario = somaTotal (somaSalario, salario);
        somaFilhos = somaTotal (somaFilhos, filhos);
        }
    }
    
    printf ("Média de salário da população: %.2f\n", media (somaSalario, participantes));
    printf ("Média de filhos da população: %.2f\n", media (somaFilhos, participantes));
    printf ("Percentual da população com salário abaixo de $1000: %.2f%%", percent (pobre, participantes));
 
return 0;  
}