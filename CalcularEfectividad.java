package CombatePokemon;

public class CalcularEfectividad {

    public static double calcularEfectividad(String tipoAtaque, String tipoDefensor) {
        //Ventaja
        if (tipoAtaque.equals("Fuego") && tipoDefensor.equals("Planta")) {
            ;
            return 2.0;
        } else if (tipoAtaque.equals("Planta") && tipoDefensor.equals("Agua")) {
            return 2.0;
        } else if (tipoAtaque.equals("Agua") && tipoDefensor.equals("Fuego")) {
            return 2.0;
        }

        //Desventaja
        else if (tipoAtaque.equals("Fuego") && tipoDefensor.equals("Agua")) {
            return 0.5;
        } else if (tipoAtaque.equals("Planta") && tipoDefensor.equals("Fuego")) {
            return 0.5;
        } else if (tipoAtaque.equals("Agua") && tipoDefensor.equals("Planta")) {
            return 0.5;
        }

        //Mismo tipo o ineficaz
        else return 1.0;
    }
}
