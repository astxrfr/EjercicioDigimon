import java.util.Scanner;

public class Main {
    public static final Evolution EVOLUTION_CRITICAL_HIT =
            new Evolution("Stealthy", Effect.ATK, (x) -> x*2.5, 25);
    public static final Evolution EVOLUTION_TANK_UNIT =
            new Evolution("Mega", Effect.DEF, (x) -> x*1.8, 100);
    public static final Evolution EVOLUTION_PEN =
            new Evolution("Sharp", Effect.PEN, (x) -> x*1.4, 50);

    public static Digimon AGUMON = new Digimon(
            "Agumon", DigimonType.FIRE, 45, 20, EVOLUTION_CRITICAL_HIT
    );
    public static Digimon GOMAMON = new Digimon(
            "Gomamon", DigimonType.WATER, 35, 40, EVOLUTION_TANK_UNIT
    );
    public static Digimon PALMON = new Digimon(
            "Palmon", DigimonType.PLANT, 30, 25, EVOLUTION_PEN
    );
    public static Digimon ELECMON = new Digimon(
            "Elecmon", DigimonType.ELECTRIC, 75, 40
    );

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresar el nombre del entrenador 1: ");
        String nombreEntrenador1 = sc.next();
        System.out.println("Ingresar el nombre del entrenador 2: ");
        String nombreEntrenador2 = sc.next();

        Digimon[] equipo1 = crearEquipo();
        Digimon[] equipo2 = crearEquipo();

        boolean[] usados1 = new boolean[4];
        boolean[] usados2 = new boolean[4];

        int victorias1 = 0;
        int victorias2 = 0;

        // --- Ciclo de 4 rondas ---
        for (int ronda = 1; ronda <= 4; ronda++) {
            System.out.println("\n=== RONDA " + ronda + " ===");

            int idx1 = elegirDigimon(sc, equipo1, usados1, nombreEntrenador1);
            int idx2 = elegirDigimon(sc, equipo2, usados2, nombreEntrenador2);

            Digimon d1 = equipo1[idx1];
            Digimon d2 = equipo2[idx2];

            usados1[idx1] = true;
            usados2[idx2] = true;

            d1.resetDmgTaken();
            d2.resetDmgTaken();

            d1.attack(d2);
            d2.attack(d1);

            System.out.println("¡"+d1.getName()+" Ataca a "+d2.getName()+" infligiendo "+d2.getDmgTaken()+" puntos de daño!");
            System.out.println("¡"+d2.getName()+" Ataca a "+d1.getName()+" infligiendo "+d1.getDmgTaken()+" puntos de daño!");

            if (d1.getDmgTaken() > d2.getDmgTaken()) {
                System.out.println("Gana la ronda: "+nombreEntrenador1+" (" + d2.getName() + ")");
                victorias2++;
            } else if (d2.getDmgTaken() > d1.getDmgTaken()) {
                System.out.println("Gana la ronda: "+nombreEntrenador2+" (" + d1.getName() + ")");
                victorias1++;
            } else {
                System.out.println("Empate en esta ronda");
            }
        }

        System.out.println("\n=== RESULTADO FINAL ===");
        System.out.println("Entrenador "+nombreEntrenador1+": " + victorias1 + " rondas ganadas");
        System.out.println("Entrenador "+nombreEntrenador2+": " + victorias2 + " rondas ganadas");

        if (victorias1 > victorias2) {
            System.out.println("¡Gana "+nombreEntrenador1+"!");
        } else if (victorias2 > victorias1) {
            System.out.println("¡Gana "+nombreEntrenador2+"!");
        } else {
            System.out.println("¡Empate general!");
        }

        sc.close();
    }

    private static Digimon[] crearEquipo() {
        return new Digimon[] {AGUMON, GOMAMON, PALMON, ELECMON};
    }

    private static int elegirDigimon(Scanner sc, Digimon[] equipo, boolean[] usados, String nombreEntrenador) {
        int idx = -1;
        boolean valido = false;

        while (!valido) {
            System.out.println(nombreEntrenador + ", elige tu Digimon:");
            for (int i = 0; i < equipo.length; i++) {
                if (!usados[i]) {
                    System.out.println((i + 1) + ". " + equipo[i]);
                }
            }

            int seleccion = 0;
            try {
                seleccion = sc.nextInt() - 1;
            } catch (Exception e) {
                System.out.println("Selección inválida, intenta de nuevo.");
                sc.next();
                continue;
            }

            if (seleccion >= 0 && seleccion < equipo.length && !usados[seleccion]) {
                idx = seleccion;
                valido = true;
            } else {
                System.out.println("Selección inválida, intenta de nuevo.");
            }
        }

        return idx;
    }
}
