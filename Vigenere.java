import javax.swing.*;
import java.awt.*;

public class Vigenere {

    // Metodo para cifrar mensajes
    public static String cifrar(String mensaje, String clave) {

        StringBuilder resultado = new StringBuilder();

        mensaje = mensaje.toUpperCase();
        clave = clave.toUpperCase();

        int posicionClave = 0;

        for (int i = 0; i < mensaje.length(); i++) {

            char letra = mensaje.charAt(i);

            if (letra >= 'A' && letra <= 'Z') {

                char letraClave =
                        clave.charAt(posicionClave % clave.length());

                int valor =
                        (letra - 'A' + letraClave - 'A') % 26;

                resultado.append((char) (valor + 'A'));
                posicionClave++;

            } else {
                resultado.append(letra);
            }
        }

        return resultado.toString();
    }

    // Metodo para descifrar mensajes
    public static String descifrar(String mensaje, String clave) {

        StringBuilder resultado = new StringBuilder();

        mensaje = mensaje.toUpperCase();
        clave = clave.toUpperCase();

        int posicionClave = 0;

        for (int i = 0; i < mensaje.length(); i++) {

            char letra = mensaje.charAt(i);

            if (letra >= 'A' && letra <= 'Z') {

                char letraClave =
                        clave.charAt(posicionClave % clave.length());

                int valor =
                        (letra - 'A' - (letraClave - 'A') + 26) % 26;

                resultado.append((char) (valor + 'A'));
                posicionClave++;

            } else {
                resultado.append(letra);
            }
        }

        return resultado.toString();
    }

    // Validar la clave
    public static boolean claveValida(String clave) {

        if (clave == null || clave.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < clave.length(); i++) {

            char letra = Character.toUpperCase(clave.charAt(i));

            if (letra < 'A' || letra > 'Z') {
                return false;
            }
        }

        return true;
    }

    // Cifrar desde una ventana
    public static void cifrarMensaje(Component ventana) {

        String mensaje = JOptionPane.showInputDialog(
                ventana,
                "Escribe el mensaje que deseas cifrar:");

        if (mensaje == null || mensaje.trim().isEmpty()) {
            return;
        }

        String clave = JOptionPane.showInputDialog(
                ventana,
                "Escribe la clave:");

        if (!claveValida(clave)) {

            JOptionPane.showMessageDialog(
                    ventana,
                    "La clave debe contener solamente letras.");

            return;
        }

        String resultado = cifrar(mensaje, clave);

        JOptionPane.showMessageDialog(
                ventana,
                "MENSAJE CIFRADO\n\n" + resultado);
    }

    // Descifrar desde una ventana
    public static void descifrarMensaje(Component ventana) {

        String mensaje = JOptionPane.showInputDialog(
                ventana,
                "Escribe el mensaje cifrado:");

        if (mensaje == null || mensaje.trim().isEmpty()) {
            return;
        }

        String clave = JOptionPane.showInputDialog(
                ventana,
                "Escribe la clave:");

        if (!claveValida(clave)) {

            JOptionPane.showMessageDialog(
                    ventana,
                    "La clave debe contener solamente letras.");

            return;
        }

        String resultado = descifrar(mensaje, clave);

        JOptionPane.showMessageDialog(
                ventana,
                "MENSAJE DESCIFRADO\n\n" + resultado);
    }

    // Nivel 2
    public static int jugarNivel2(Component ventana) {

        String mensajeCifrado = "XUEM AQGL";
        String respuestaCorrecta = "LUNA AZUL";

        String[] pistas = {
            "El mensaje esta relacionado con la luna.",
            "La primera palabra es un satelite natural.",
            "La segunda palabra es un color."
        };

        return jugarReto(
                ventana,
                "NIVEL 2",
                mensajeCifrado,
                respuestaCorrecta,
                "MAR",
                pistas);
    }

    // Nivel 3
    public static int jugarNivel3(Component ventana) {

        String mensajeCifrado = "BFBRRNBEMOM";
        String respuestaCorrecta = "PLANETA AZUL";

        String[] pistas = {
            "Es un lugar del sistema solar.",
            "Tiene oceanos y continentes.",
            "Se le conoce por su color visto desde el espacio."
        };

        return jugarReto(
                ventana,
                "NIVEL 3",
                mensajeCifrado,
                respuestaCorrecta,
                "NUBE",
                pistas);
    }

    // Funcion para jugar los niveles
    private static int jugarReto(
            Component ventana,
            String nivel,
            String mensaje,
            String respuestaCorrecta,
            String clave,
            String[] pistas) {

        int intentos = 3;
        int pistasUsadas = 0;

        JOptionPane.showMessageDialog(
                ventana,
                nivel + ": CIFRADO VIGENERE\n\n"
                + "Descifra el siguiente mensaje:\n"
                + mensaje
                + "\n\nTienes 3 intentos."
                + "\nEscribe PISTA para recibir ayuda.");

        while (intentos > 0) {

            String respuesta = JOptionPane.showInputDialog(
                    ventana,
                    nivel
                    + "\n\nMensaje: " + mensaje
                    + "\nIntentos restantes: " + intentos
                    + "\nPistas utilizadas: " + pistasUsadas
                    + "\n\nEscribe PISTA para recibir ayuda."
                    + "\n\nIngresa tu respuesta:");

            if (respuesta == null) {
                return 0;
            }

            respuesta = respuesta.trim()
                    .toUpperCase()
                    .replaceAll("\\s+", " ");

            if (respuesta.equals("PISTA")) {

                if (pistasUsadas < pistas.length) {

                    JOptionPane.showMessageDialog(
                            ventana,
                            "PISTA " + (pistasUsadas + 1)
                            + "\n\n" + pistas[pistasUsadas]);

                    pistasUsadas++;

                } else {

                    JOptionPane.showMessageDialog(
                            ventana,
                            "Ya utilizaste todas las pistas.");
                }

            } else if (respuesta.equals(respuestaCorrecta)) {

                int puntos = 100 - (pistasUsadas * 20);

                JOptionPane.showMessageDialog(
                        ventana,
                        "¡RESPUESTA CORRECTA!\n\n"
                        + "Has descifrado el mensaje."
                        + "\nLa clave utilizada era: " + clave
                        + "\nPistas utilizadas: " + pistasUsadas
                        + "\nPuntos obtenidos: " + puntos);

                return puntos;

            } else {

                intentos--;

                JOptionPane.showMessageDialog(
                        ventana,
                        "Respuesta incorrecta."
                        + "\nIntentos restantes: " + intentos);
            }
        }

        JOptionPane.showMessageDialog(
                ventana,
                "Se terminaron tus intentos."
                + "\nLa respuesta correcta era: "
                + respuestaCorrecta
                + "\nPuntos obtenidos: 0");

        return 0;
    }

    // Debilidades del cifrado Vigenere
    public static void mostrarDebilidades(Component ventana) {

        JOptionPane.showMessageDialog(
                ventana,
                "DEBILIDADES DEL CIFRADO VIGENERE\n\n"

                + "1. CLAVES CORTAS:\n"
                + "Si la clave es corta, se repite muchas veces.\n\n"

                + "2. CLAVES FACILES DE ADIVINAR:\n"
                + "Una clave sencilla puede facilitar el descifrado.\n\n"

                + "3. ANALISIS DE FRECUENCIA:\n"
                + "Se pueden estudiar los patrones de las letras "
                + "para intentar descubrir el mensaje original.\n\n"

                + "4. REUTILIZACION DE CLAVES:\n"
                + "Usar la misma clave en varios mensajes puede "
                + "facilitar el analisis de la informacion.\n\n"

                + "El cifrado Vigenere fue importante en la historia, "
                + "pero actualmente no es seguro para proteger "
                + "informacion importante.");
    }
}