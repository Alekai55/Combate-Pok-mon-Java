package CombatePokemon;

import java.util.Scanner;

public class CalcularDano {

    public static int calcularDano(int poderAtaque, int defensaRival, int nivelAtacante) {
        int dano = (poderAtaque * nivelAtacante / defensaRival) / 2;
        return dano;
    }
}

