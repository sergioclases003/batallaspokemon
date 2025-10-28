package batallaspokemon;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class batallapokemon {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // pokemon 1 (p1)
        String pokemon1 = "Pikachu";
        int vida1 = 120;
        int mp1 = 50;
        int danhoGolpe1 = 10;
        int defensa1 = 5;
        String golpeEspecial1 = "Impactrueno";
        int danhoEspecial1 = 40;
        int mpGolpeEspecial1 = 15;

        // pokemon 2 (p2)
        String pokemon2 = "Charmander";
        int vida2 = 130;
        int mp2 = 40;
        int danhoGolpe2 = 12;
        int defensa2 = 6;
        String golpeEspecial2 = "Lanzallamas";
        int danhoEspecial2 = 35;
        int mpGolpeEspecial2 = 20;

     
        boolean turnoPokemon1 = true;     //  true = turno  pok1, false = turno de pok2

        
        while (vida1 > 0 && vida2 > 0) {  // bucle de batalla
            // Mostrar estado
            System.out.println("\n------------------------------------");

            System.out.println("\n--------- ESTADO ---------");
            System.out.println(pokemon1 + " -> Vida: " + vida1 + " | MP: " + mp1);
            System.out.println(pokemon2 + " -> Vida: " + vida2 + " | MP: " + mp2);

            if (turnoPokemon1) {
            	//pokemon 2 TURNO

                System.out.println("\nTurno de " + pokemon1);
                System.out.println("Elige ataque: 1) Normal (" + danhoGolpe1 + ")  2) " + golpeEspecial1 + " (" + danhoEspecial1 + ", cuesta " + mpGolpeEspecial1 + " MP)");
                int opcion = sc.nextInt();

                int tirada = random.nextInt(20) + 1; // dado de 1 a 20
                int danho = 0;

                if (opcion == 1) {  //Ataque normal
                    if (tirada == 1) {
                        System.out.println(pokemon1 + " falla el ataque.");
                    } else {
                        danho = danhoGolpe1 - defensa2;
                        if (tirada == 20) {
                            danho = (int)(danho * 1.5);
                            System.out.println("¡Golpe crítico!");
                        }
                        if (danho < 0) danho = 0;
                        vida2 -= danho;
                        System.out.println(pokemon1 + " hace " + danho + " puntos de daño a " + pokemon2);
                    }
                } else {
                    if (mp1 >= mpGolpeEspecial1) {
                        mp1 -= mpGolpeEspecial1;
                        if (tirada == 1) {
                            System.out.println(pokemon1 + " falla el ataque especial.");
                        } else {
                            danho = danhoEspecial1 - defensa2;
                            if (tirada == 20) {
                                danho = (int)(danho * 1.5);
                                System.out.println("¡Golpe crítico!");
                            }
                            if (danho < 0) danho = 0;
                            vida2 -= danho;
                            System.out.println(pokemon1 + " usa " + golpeEspecial1 + " y hace " + danho + " puntos de daño a " + pokemon2);
                        }
                    } else {
                        System.out.println(pokemon1 + " no tiene suficientes MP y pierde el turno.");
                    }
                }
            } else {
            	//pokemon 2 TURNO
                System.out.println("\nTurno de " + pokemon2);
                System.out.println("Elige ataque: 1) Normal (" + danhoGolpe2 + ")  2) " + golpeEspecial2 + " (" + danhoEspecial2 + ", cuesta " + mpGolpeEspecial2 + " MP)");
                int opcion = sc.nextInt();

                int tirada = random.nextInt(20) + 1;
                int danho = 0;

                if (opcion == 1) {
                    if (tirada == 1) {
                        System.out.println(pokemon2 + " falla el ataque.");
                    } else {
                        danho = danhoGolpe2 - defensa1;
                        if (tirada == 20) {
                            danho = (int)(danho * 1.5);
                            System.out.println("¡Golpe crítico!");
                        }
                        if (danho < 0) danho = 0;
                        vida1 -= danho;
                        System.out.println(pokemon2 + " hace " + danho + " puntos de daño a " + pokemon1);
                    }
                } else {
                    if (mp2 >= mpGolpeEspecial2) {
                        mp2 -= mpGolpeEspecial2;
                        if (tirada == 1) {
                            System.out.println(pokemon2 + " falla el ataque especial.");
                        } else {
                            danho = danhoEspecial2 - defensa1;
                            if (tirada == 20) {
                                danho = (int)(danho * 1.5);
                                System.out.println("¡Golpe crítico!");
                            }
                            if (danho < 0) danho = 0;
                            vida1 -= danho;
                            System.out.println(pokemon2 + " usa " + golpeEspecial2 + " y hace " + danho + " puntos de daño a " + pokemon1);
                        }
                    } else {
                        System.out.println(pokemon2 + " no tiene suficientes MP y pierde el turno.");
                    }
                }
            }

            // Cambiar turno
            turnoPokemon1 = !turnoPokemon1;
        }

        // Resultado final
        System.out.println("\n--- FIN DE LA BATALLA ---");
        if (vida1 <= 0 && vida2 <= 0) {
            System.out.println("¡Empate!");
        } else if (vida1 <= 0) {
            System.out.println(pokemon2 + " gana la batalla.");
        } else {
            System.out.println(pokemon1 + " gana la batalla.");
        }
    }
}
