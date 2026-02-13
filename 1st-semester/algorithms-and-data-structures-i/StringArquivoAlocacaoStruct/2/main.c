#include <stdio.h>
#include <stdlib.h>

int readLine (FILE *entrada, char line [100]){
    return fscanf(entrada, " %[^\n]", line) == 1;
}

void arrayAlloc (char list [10]){}