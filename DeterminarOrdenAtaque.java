package CombatePokemon;

public class DeterminarOrdenAtaque {

    public static int DeterminarOrdenAtaque(int velocidad1, int velocidad2) {
        if (velocidad1 > velocidad2) {
            return 1;
        } else if (velocidad2 > velocidad1) {
            return 2;
        } else {
            if (Math.random() < 0.5) {
                return 1;
            } else {
                return 2;
            }
        }
    }
}
