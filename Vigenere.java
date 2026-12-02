import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Vigenere {

    // CIFRAR Y DESCIFRAR

    public static String cifrar(String mensaje, String clave) {
        return procesar(mensaje, clave, true);
    }

    public static String descifrar(String mensaje, String clave) {
        return procesar(mensaje, clave, false);
    }

    private static String procesar(String mensaje, String clave, boolean cifrar) {
        if (!claveValida(clave)) return "";

        mensaje = mensaje.toUpperCase();
        clave = clave.toUpperCase();

        StringBuilder resultado = new StringBuilder();
        int posicion = 0;

        for (char c : mensaje.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                int letra = c - 'A';
                int valor = clave.charAt(posicion++ % clave.length()) - 'A';

                resultado.append((char) ('A' +
                    (cifrar ? (letra + valor) % 26 : (letra - valor + 26) % 26)));
            } else {
                resultado.append(c);
            }
        }
        return resultado.toString();
    }

    public static boolean claveValida(String clave) {
        return clave != null && clave.matches("[a-zA-Z]+");
    }

    // HERRAMIENTAS DE CIFRADO Y DESCIFRADO

    public static void cifrarMensaje(Component ventana) {
        String mensaje = JOptionPane.showInputDialog(ventana, "Escribe el mensaje:");
        if (mensaje == null || mensaje.trim().isEmpty()) return;

        String clave = JOptionPane.showInputDialog(ventana, "Ingresa la clave:");
        if (!claveValida(clave)) {
            JOptionPane.showMessageDialog(ventana, "Clave inválida. Utiliza solamente letras.");
            return;
        }

        JOptionPane.showMessageDialog(ventana,
            "Mensaje cifrado:\n" + cifrar(mensaje, clave));
    }

    public static void descifrarMensaje(Component ventana) {
        String mensaje = JOptionPane.showInputDialog(ventana, "Escribe el mensaje cifrado:");
        if (mensaje == null || mensaje.trim().isEmpty()) return;

        String clave = JOptionPane.showInputDialog(ventana, "Ingresa la clave:");
        if (!claveValida(clave)) {
            JOptionPane.showMessageDialog(ventana, "Clave inválida. Utiliza solamente letras.");
            return;
        }

        JOptionPane.showMessageDialog(ventana,
            "Mensaje descifrado:\n" + descifrar(mensaje, clave));
    }

    // NIVEL 2: RETOS ALEATORIOS

    public static int jugarNivel2(Component ventana) {
        String[][] retos = {
            {"LUNA AZUL", "MAR", "Es un objeto del cielo.", "Tiene dos palabras.", "La primera palabra tiene cuatro letras."},
            {"GATO NEGRO", "SOL", "Es un animal doméstico.", "Tiene dos palabras.", "La segunda palabra es un color."},
            {"FLOR ROJA", "LUZ", "Es un elemento natural.", "Tiene dos palabras.", "La primera palabra es una planta."},
            {"CASA GRANDE", "RED", "Es un lugar para vivir.", "Tiene dos palabras.", "La primera palabra tiene cuatro letras."}
        };

        return jugarReto(ventana, 2, retos);
    }

    // NIVEL 3: RETOS ALEATORIOS

    public static int jugarNivel3(Component ventana) {
        String[][] retos = {
            {"PLANETA AZUL", "NUBE", "Se relaciona con el espacio.", "Tiene dos palabras.", "La primera palabra tiene siete letras."},
            {"MENSAJE OCULTO", "CLAVE", "Se relaciona con la comunicación.", "Tiene dos palabras.", "La segunda significa escondido."},
            {"DATOS SECRETOS", "LUNA", "Se relaciona con la información.", "Tiene dos palabras.", "La segunda significa confidenciales."},
            {"RED SEGURA", "SOL", "Se relaciona con informática.", "Tiene dos palabras.", "La primera palabra tiene tres letras."}
        };

        return jugarReto(ventana, 3, retos);
    }

    // SISTEMA GENERAL DE RETOS

    private static int jugarReto(Component ventana, int nivel, String[][] retos) {
        String[] reto = retos[new Random().nextInt(retos.length)];
        String respuesta = reto[0];
        String clave = reto[1];
        String mensaje = cifrar(respuesta, clave);

        int intentos = 3, pistas = 0;

        JOptionPane.showMessageDialog(ventana,
            "NIVEL " + nivel + " - VIGENERE\n\n" +
            "Descifra el mensaje:\n" + mensaje +
            "\nTienes 3 intentos.\nEscribe PISTA para obtener ayuda.");

        while (intentos > 0) {
            String entrada = JOptionPane.showInputDialog(ventana,
                "Mensaje: " + mensaje +
                "\nIntentos: " + intentos +
                "\nTu respuesta:");

            if (entrada == null) return 0;
            entrada = entrada.trim().toUpperCase();

            if (entrada.equals("PISTA")) {
                if (pistas < 3) {
                    JOptionPane.showMessageDialog(ventana, reto[pistas + 2]);
                    pistas++;
                } else {
                    JOptionPane.showMessageDialog(ventana, "Ya utilizaste todas las pistas.");
                }
                continue;
            }

            if (entrada.equals(respuesta)) {
                int puntos = 100 - pistas * 20;

                JOptionPane.showMessageDialog(ventana,
                    "¡CORRECTO!\nRespuesta: " + respuesta +
                    "\nPistas utilizadas: " + pistas +
                    "\nPuntos obtenidos: " + puntos);

                return puntos;
            }

            intentos--;
            if (intentos > 0)
                JOptionPane.showMessageDialog(ventana, "Incorrecto. Te quedan " + intentos + " intentos.");
        }

        JOptionPane.showMessageDialog(ventana,
            "Se terminaron tus intentos.\nRespuesta correcta: " + respuesta);

        return 0;
    }

    // DEBILIDADES DE VIGENERE

    public static void mostrarDebilidades(Component ventana) {
        JOptionPane.showMessageDialog(ventana,
            "DEBILIDADES DEL CIFRADO VIGENERE\n\n" +
            "- Puede ser vulnerable si la clave es corta.\n" +
            "- La repetición de claves puede revelar patrones.\n" +
            "- El análisis de frecuencias puede ayudar a encontrar la clave.\n" +
            "- Si se conoce la clave, el mensaje puede descifrarse.");
    }
}