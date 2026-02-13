#include <windows.h>

void playNote(int freq, int duration) {
    Beep(freq, duration);
    Sleep(50); // pequena pausa entre notas
}

int main() {
    playNote(392, 400); // G
    playNote(392, 400); // G
    playNote(440, 400); // A
    playNote(392, 400); // G
    playNote(523, 400); // C
    playNote(494, 400); // B
    // Isso é o começo de "Parabéns pra Você"
    return 0;
}