import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClienteClavesTCP {

    public static void main(String[] args) {
        final String HOST = "127.0.0.1";
        final int PUERTO = 5100;

        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Conectado al servicio de contraseñas.");

            boolean salir = false;
            while (!salir) {
                System.out.println("1. Evaluar contraseña");
                System.out.println("2. Generar contraseña");
                System.out.println("3. Salir");
                System.out.print("Elige una opción: ");

                String opcion = teclado.readLine();
                if (opcion == null) {
                    break;
                }

                switch (opcion.trim()) {
                    case "1":
                        System.out.print("Introduce la contraseña a evaluar: ");
                        String pass = teclado.readLine();
                        salida.println("EVALUAR " + pass);
                        System.out.println("Fortaleza: " + entrada.readLine());
                        break;

                    case "2":
                        System.out.print("Introduce la longitud (8-32): ");
                        String longitud = teclado.readLine();
                        salida.println("GENERAR " + longitud);
                        System.out.println("Respuesta: " + entrada.readLine());
                        break;

                    case "3":
                        salida.println("FIN");
                        System.out.println("Servidor: " + entrada.readLine());
                        salir = true;
                        break;

                    default:
                        System.out.println("Opción no válida. Elige 1, 2 o 3.");
                        break;
                }
            }

        } catch (IOException e) {
            System.err.println("Error en el cliente: " + e.getMessage());
        }
    }
}