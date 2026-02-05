package CombatePokemon;

public class AplicarEstado {

    public static int aplicarEstado(String estado, int vidaActual) {
        if (estado.equals("veneno")) {
            int dano = (int) (vidaActual * 0.10);
            return vidaActual - dano;
        } else if (estado.equals("quemado")) {
            int dano = (int) (vidaActual * 0.06);
            return vidaActual - dano;
        } else if (estado.equals("paralizado")) {
            System.out.println("¡¡Está paralizado!!");
            return vidaActual;
        }else return vidaActual;
    }
}
