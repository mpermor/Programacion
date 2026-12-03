import java.util.Scanner;

public class CifradoCesar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena = "";
        String cadenaCifrada = "";
        String cadenaDescifrada = "";
        System.out.print("Introduce una cadena: ");
        cadena = sc.nextLine();
        cadenaCifrada = encriptar(cadena);
        System.out.println("La cadena cifrada es: " + cadenaCifrada);
        cadenaDescifrada = desencriptar(cadenaCifrada);
        System.out.println("La cadena descifrada es: " + cadenaDescifrada);
    }
    public static String encriptar(String cadena) {    
        String cadenaCifrada = "";
        for(int i = 0; i < cadena.length(); i++){
            cadenaCifrada += (char) (cadena.charAt(i) + 3);
        }
        return cadenaCifrada;
    }
    public static String desencriptar(String cadena) {    
        String cadenaDescifrada = "";
        for(int i = 0; i < cadena.length(); i++){
            cadenaDescifrada += (char) (cadena.charAt(i) - 3);
        }
        return cadenaDescifrada;
    }
}

