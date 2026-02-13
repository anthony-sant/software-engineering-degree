#include <stdio.h>
#define PI 3.1416

void calcCircunferencia (float R, float *compr, float *area){
    *compr = 2 * PI * R;
    *area = PI * R * R;

}

int main (){
    float comp;
    float are;
    float R;
    float *compr = &comp, *area = &are;
    printf ("Digite o raio:\n");
    scanf ("%f", &R);
    calcCircunferencia (R, &comp, &are);
    printf ("Área: %.2f\nCircunferência: %.2f\n", *compr, *area);
    return 0;
}