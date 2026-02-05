package CombatePokemon;

public class GolpeCritico {

    public static boolean golpeCritico() {
        double probabilidadCritico = Math.random();

        if (probabilidadCritico < 0.15) {
            return true;
        } else {
            return false;
        }
    }
}
