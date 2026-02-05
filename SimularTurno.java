package CombatePokemon;

public class SimularTurno {
    public static void main(String[] args) {
        simularTurno("Pikachu ", 55, 40, 10, "Agua", "Fuego");
    }

    public static int simularTurno(String atacante, int poder, int defensa, int nivel, String tipoAtaque, String
            tipoDefensor) {
        System.out.println("---Turno de " + atacante + " ---");

        int dano = CalcularDano.calcularDano(poder, defensa, nivel);

        double multiplicador = CalcularEfectividad.calcularEfectividad(tipoAtaque, tipoDefensor);

        dano = (int) (dano * multiplicador);

        if (multiplicador == 2.0) {
            System.out.println("¡¡Es muy eficaz!!");
        } else if (multiplicador == 1.0) {
            System.out.println("No es muy eficaz...");
        }

        if (GolpeCritico.golpeCritico()) {
            dano = dano * 2;
            System.out.println("¡¡Golpe crítico!!");
        }

        System.out.println(atacante + "ha infligido " + dano + " puntos de daño");
        return dano;
    }
}
