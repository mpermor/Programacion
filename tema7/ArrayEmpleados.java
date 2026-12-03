public class ArrayEmpleados {
    public static void main(String[] args){
        String[] empleados = {
            "Ana", "Luis", "Carlos", "María", "Pedro",
            "Lucía", "Jorge", "Elena", "Sofía", "Pablo",
            "Marta", "Diego", "Laura", "Javier", "Paula",
            "Raúl", "Alba", "David", "Sara", "Sergio",
            "Nuria", "Iván", "Carmen", "Adrián", "Irene",
            "Rubén", "Clara", "Óscar", "Patricia", "Hugo"
        };
        int[] horasTrabajadas = {
            40, 38, 42, 40, 35,
            45, 40, 39, 41, 40,
            37, 44, 40, 36, 40,
            42, 38, 40, 41, 39,
            40, 43, 35, 40, 38,
            40, 41, 37, 40, 42
        };
        for(int i = 0; i < empleados.length; i++){
            System.out.println(empleados[i] + " cobrará " + horasTrabajadas[i] * 20 + " euros");
        }
    }
}
