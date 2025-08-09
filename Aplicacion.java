
import java.util.ArrayList;
import java.util.Random;

public class Aplicacion {
    public static void main(String[] args) {
        System.out.print("Por favor ingresa un número entre 1 - 100 para adivinar: ");
        String linea = System.console().readLine();
        int num = Integer.parseInt(linea);
        
        Random random = new Random();
        int numeroAleatorio = random.nextInt(100) + 1; // Genera un número aleatorio entre 1 y 100
        ArrayList<Integer> intentos = new ArrayList<>();
        int contador = 0;
        boolean adivinado = false;
        
        while (!adivinado) {
            intentos.add(num);
            contador++;
            String mensaje = AdivinaNumero.compararNumeros(num, numeroAleatorio);
            System.out.println(mensaje);
            
            if (mensaje.equals("¡Has conseguido adivinar el número!")) {
                adivinado = true;
            } else {
                System.out.print("Por favor ingresa otro número: ");
                linea = System.console().readLine();
                num = Integer.parseInt(linea);
            }
        }
        
        System.out.println("Te tomó " + contador + " veces adivinar el número.");
        System.out.print("Tus intentos fueron: ");
        for (Integer intento : intentos) {
            System.out.print(intento + " ");
        }
    }
}
