import java.util.Scanner;

public class PiedraPapelTijera {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int eleccionJugador;
        int eleccionOrdenador;
        int victorias = 0;
        int derrotas = 0;
        int empates = 0;
        do {
            mostrarMenu();
            eleccionJugador = sc.nextInt();
            //comprobamos que ha elegido una opción válida
            if(eleccionJugador >= 1 && eleccionJugador <= 3) {
                eleccionOrdenador = (int)(Math.random() * 3 + 1);
                //mostramos lo que sacó el ordenador
                mostrarEleccion(eleccionOrdenador);
                //vemos si ha ganado o no
                if(eleccionJugador == 1 && eleccionOrdenador == 3 || eleccionJugador == 2 && eleccionOrdenador == 1 || eleccionJugador == 3 && eleccionOrdenador == 2) {
                    System.out.println("¡Has ganado! :D");
                    victorias++;
                } else if(eleccionJugador == 1 && eleccionOrdenador == 2 || eleccionJugador == 2 && eleccionOrdenador == 3 || eleccionJugador == 3 && eleccionOrdenador == 1) {
                    System.out.println("Has perdido :(");
                    derrotas++;
                } else {
                    System.out.println("¡Empate!");
                    empates++;
                }
                //mostramos contadores
                System.out.println("Victorias: " + victorias);
                System.out.println("Derrotas: " + derrotas);
                System.out.println("Empates: " + empates);
            } else if(eleccionJugador != 4) {
                System.out.println("¡Error! Opción no válida");
            }
        } while(eleccionJugador != 4);
        sc.close();
    }

    public static void mostrarMenu(){
        System.out.println("PIEDRA, PAPEL O TIJERA");
        System.out.println("1. Piedra");
        System.out.println("2. Papel");
        System.out.println("3. Tijera");
        System.out.println("4. Salir");
        System.out.print("Elige: ");
    }
    
    public static void mostrarEleccion(int eleccionOrdenador) {
        switch (eleccionOrdenador) {
            case 1:
                System.out.println("El ordenador sacó piedra");
                break;
            case 2:
                System.out.println("El ordenador sacó papel");
                break;
            case 3:
                System.out.println("El ordenador sacó tijera");
                break;
        }
    }
}
