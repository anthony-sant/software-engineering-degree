#include <stdio.h>
int main (){
   int base=100, preco1=80, preco2=50, preco3=95, preco4=130, final, idade;
    printf ("Digite as idades dos conveniados ('-1' encerra o cálculo): \n");
    do{
        scanf("%d", &idade);
        if (idade<-1){
            printf ("Dígito inválido! \n");
            }
        if (idade>=-1){
            if (idade==-1){
                printf ("Cálculo encerrado.");
            }
            else if(idade<10 && idade>=0){
                final=base+preco1;
            }
            else if (idade<=30){
                final=base+preco2;
            }
            else if (idade<=60){
                final=base+preco3;
            }
            else if (idade>60){
                final=base+preco4;
            }
            if (idade>-1){
            printf("O valor do plano para %d anos é %d. \n", idade, final);
            }
        }
    }while (idade!=-1);
        
return 0;  
}