import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class ServidorClavesTCP {

    public static void main(String[] args) {
        final int PUERTO = 5100;

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("ServidorClavesTCP escuchando en el puerto " + PUERTO + "...");

            // Bucle para atender clientes uno por turno
            while (true) {
                try (Socket cliente = servidor.accept();
                     BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                     PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)) {

                    System.out.println("Cliente conectado desde " + cliente.getInetAddress().getHostAddress());

                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        linea = linea.trim();

                        // Si el cliente envía FIN, respondemos ADIOS y cerramos su sesión
                        if (linea.equalsIgnoreCase("FIN")) {
                            salida.println("ADIOS");
                            break;
                        }

                        // Separamos el comando del argumento por el primer espacio
                        String[] partes = linea.split(" ", 2);
                        String comando = partes[0].toUpperCase();

                        if (comando.equals("EVALUAR")) {
                            if (partes.length < 2 || partes[1].isEmpty()) {
                                salida.println("ERROR_PARAMETRO");
                            } else {
                                salida.println(evaluarPassword(partes[1]));
                            }
                        } else if (comando.equals("GENERAR")) {
                            if (partes.length < 2) {
                                salida.println("ERROR_PARAMETRO");
                            } else {
                                salida.println(generarPassword(partes[1].trim()));
                            }
                        } else {
                            salida.println("ERROR_COMANDO");
                        }
                    }

                } catch (IOException e) {
                    System.err.println("Error con el cliente: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.err.println("Error al iniciar el servidor: " + e.getMessage());
        }
    }

    // Evalúa la fortaleza según las reglas exactas del enunciado
    private static String evaluarPassword(String pass) {
        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneDigito = false;

        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinuscula = true;
            } else if (Character.isDigit(c)) {
                tieneDigito = true;
            }
        }

        if (pass.length() >= 8 && tieneMayuscula && tieneMinuscula && tieneDigito) {
            return "FUERTE";
        } else if (pass.length() >= 6) {
            return "MEDIA";
        } else {
            return "DEBIL";
        }
    }

    // Genera una contraseña aleatoria de longitud entre 8 y 32
    private static String generarPassword(String parametroLongitud) {
        int longitud;
        try {
            longitud = Integer.parseInt(parametroLongitud);
        } catch (NumberFormatException e) {
            return "ERROR_PARAMETRO";
        }

        if (longitud < 8 || longitud > 32) {
            return "ERROR_PARAMETRO";
        }

        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789?$!@#%&";
        Random random = new Random();
        StringBuilder clave = new StringBuilder();

        for (int i = 0; i < longitud; i++) {
            int indice = random.nextInt(caracteres.length());
            clave.append(caracteres.charAt(indice));
        }

        return clave.toString();
    }
}