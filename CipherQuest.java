import javax.swing.*;
import java.awt.*;

public class CipherQuest extends JFrame {

    private int puntuacionTotal = 0;

    public CipherQuest() {

        setTitle("Cipher Quest");
        setSize(600, 780);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Titulo
        JPanel encabezado = new JPanel(new GridLayout(2, 1));
        encabezado.setBackground(new Color(35, 35, 35));
        encabezado.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 10, 10));

        JLabel titulo = new JLabel(
                "CIPHER QUEST", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitulo = new JLabel(
                "JUEGOS DE RETOS CRIPTOGRAFICOS",
                SwingConstants.CENTER);
        subtitulo.setForeground(Color.WHITE);
        subtitulo.setFont(new Font("Arial", Font.BOLD, 16));

        encabezado.add(titulo);
        encabezado.add(subtitulo);

        // Menu principal
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(13, 1, 10, 10));
        panel.setBackground(new Color(35, 35, 35));
        panel.setBorder(
                BorderFactory.createEmptyBorder(10, 50, 15, 50));

        JButton jugar = crearBoton("1. Iniciar juego - Nivel 1");
        jugar.addActionListener(e -> jugarNivel1());
        panel.add(jugar);

        JButton cifrar = crearBoton("2. Cifrar mensaje - Cesar");
        cifrar.addActionListener(e -> cifrarMensaje());
        panel.add(cifrar);

        JButton descifrar = crearBoton("3. Descifrar mensaje - Cesar");
        descifrar.addActionListener(e -> descifrarMensaje());
        panel.add(descifrar);

        JButton instrucciones = crearBoton("4. Instrucciones");
        instrucciones.addActionListener(e -> mostrarInstrucciones());
        panel.add(instrucciones);

        JButton puntos = crearBoton("5. Ver puntuacion");
        puntos.addActionListener(e -> mostrarPuntuacion());
        panel.add(puntos);

        JButton debilidadesCesar =
                crearBoton("6. Debilidades del cifrado Cesar");
        debilidadesCesar.addActionListener(e -> mostrarDebilidadesCesar());
        panel.add(debilidadesCesar);

        JButton nivel2 = crearBoton("7. Jugar Nivel 2 - Vigenere");
        nivel2.addActionListener(e -> jugarNivel2());
        panel.add(nivel2);

        JButton nivel3 = crearBoton("8. Jugar Nivel 3 - Vigenere");
        nivel3.addActionListener(e -> jugarNivel3());
        panel.add(nivel3);

        JButton cifrarVigenere =
                crearBoton("9. Cifrar mensaje - Vigenere");
        cifrarVigenere.addActionListener(
                e -> Vigenere.cifrarMensaje(this));
        panel.add(cifrarVigenere);

        JButton descifrarVigenere =
                crearBoton("10. Descifrar mensaje - Vigenere");
        descifrarVigenere.addActionListener(
                e -> Vigenere.descifrarMensaje(this));
        panel.add(descifrarVigenere);

        JButton debilidadesVigenere =
                crearBoton("11. Debilidades del cifrado Vigenere");
        debilidadesVigenere.addActionListener(
                e -> Vigenere.mostrarDebilidades(this));
        panel.add(debilidadesVigenere);

        JButton reiniciar = crearBoton("12. Reiniciar juego");
        reiniciar.addActionListener(e -> reiniciarJuego());
        panel.add(reiniciar);

        JButton salir = crearBoton("13. Salir");
        salir.addActionListener(e -> salirJuego());
        panel.add(salir);

        // Panel con desplazamiento para mostrar todos los botones
        JScrollPane desplazamiento = new JScrollPane(panel);
        desplazamiento.setBorder(null);
        desplazamiento.getVerticalScrollBar().setUnitIncrement(15);

        add(encabezado, BorderLayout.NORTH);
        add(desplazamiento, BorderLayout.CENTER);
    }

    // Crear botones
    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.PLAIN, 15));
        boton.setBackground(new Color(65, 65, 65));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);

        return boton;
    }

    // Cifrado Cesar
    public static String cifrarCesar(
            String texto, int desplazamiento) {

        StringBuilder resultado = new StringBuilder();

        desplazamiento = Math.floorMod(desplazamiento, 26);

        for (int i = 0; i < texto.length(); i++) {

            char letra = texto.charAt(i);

            if (letra >= 'A' && letra <= 'Z') {

                letra = (char) ('A' +
                        (letra - 'A' + desplazamiento) % 26);

            } else if (letra >= 'a' && letra <= 'z') {

                letra = (char) ('a' +
                        (letra - 'a' + desplazamiento) % 26);
            }

            resultado.append(letra);
        }

        return resultado.toString();
    }

    // Descifrado Cesar
    public static String descifrarCesar(
            String texto, int desplazamiento) {

        return cifrarCesar(texto, -desplazamiento);
    }

    // Nivel 1 - Cesar
    private void jugarNivel1() {

        String mensajeCifrado = "KROD";
        String respuestaCorrecta = "HOLA";

        String[] pistas = {
            "El mensaje utiliza el cifrado Cesar.",
            "Cada letra avanzo tres posiciones.",
            "La palabra tiene cuatro letras."
        };

        int intentos = 3;
        int pistasUsadas = 0;

        JOptionPane.showMessageDialog(
                this,
                "NIVEL 1: DESCIFRA EL MENSAJE\n\n"
                + "Mensaje secreto: " + mensajeCifrado
                + "\nTienes 3 intentos."
                + "\nEscribe PISTA para recibir ayuda.");

        while (intentos > 0) {

            String respuesta = JOptionPane.showInputDialog(
                    this,
                    "Mensaje secreto: " + mensajeCifrado
                    + "\nIntentos restantes: " + intentos
                    + "\nPistas utilizadas: " + pistasUsadas
                    + "\n\nIngresa tu respuesta:");

            if (respuesta == null) {
                return;
            }

            respuesta = respuesta.trim();

            if (respuesta.equalsIgnoreCase("PISTA")) {

                if (pistasUsadas < pistas.length) {

                    JOptionPane.showMessageDialog(
                            this,
                            "PISTA " + (pistasUsadas + 1)
                            + "\n" + pistas[pistasUsadas]);

                    pistasUsadas++;

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Ya utilizaste todas las pistas.");
                }

            } else if (respuesta.equalsIgnoreCase(respuestaCorrecta)) {

                int puntos = 100 - (pistasUsadas * 20);

                puntuacionTotal += puntos;

                JOptionPane.showMessageDialog(
                        this,
                        "¡FELICIDADES!\n"
                        + "Descifraste correctamente el mensaje."
                        + "\nRespuesta: " + respuestaCorrecta
                        + "\nPistas utilizadas: " + pistasUsadas
                        + "\nGanaste " + puntos + " puntos."
                        + "\nPuntuacion acumulada: " + puntuacionTotal);

                return;

            } else {

                intentos--;

                JOptionPane.showMessageDialog(
                        this,
                        "Respuesta incorrecta."
                        + "\nIntentos restantes: " + intentos);
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Se terminaron tus intentos."
                + "\nLa respuesta correcta era: "
                + respuestaCorrecta);
    }

    // Nivel 2 - Vigenere
    private void jugarNivel2() {

        int puntos = Vigenere.jugarNivel2(this);

        puntuacionTotal += puntos;

        if (puntos > 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Puntos agregados: " + puntos
                    + "\nPuntuacion total: " + puntuacionTotal);
        }
    }

    // Nivel 3 - Vigenere
    private void jugarNivel3() {

        int puntos = Vigenere.jugarNivel3(this);

        puntuacionTotal += puntos;

        if (puntos > 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Puntos agregados: " + puntos
                    + "\nPuntuacion total: " + puntuacionTotal);
        }
    }

    // Cifrar mensaje Cesar
    private void cifrarMensaje() {

        String mensaje = JOptionPane.showInputDialog(
                this, "Ingrese el mensaje:");

        if (mensaje == null || mensaje.isEmpty()) {
            return;
        }

        String valor = JOptionPane.showInputDialog(
                this, "Ingrese el desplazamiento:");

        if (valor == null) {
            return;
        }

        try {

            int desplazamiento = Integer.parseInt(valor);

            String cifrado = cifrarCesar(mensaje, desplazamiento);

            JOptionPane.showMessageDialog(
                    this, "Mensaje cifrado: " + cifrado);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Ingrese un numero valido.");
        }
    }

    // Descifrar mensaje Cesar
    private void descifrarMensaje() {

        String mensaje = JOptionPane.showInputDialog(
                this, "Ingrese el mensaje cifrado:");

        if (mensaje == null || mensaje.isEmpty()) {
            return;
        }

        String valor = JOptionPane.showInputDialog(
                this, "Ingrese el desplazamiento:");

        if (valor == null) {
            return;
        }

        try {

            int desplazamiento = Integer.parseInt(valor);

            String descifrado =
                    descifrarCesar(mensaje, desplazamiento);

            JOptionPane.showMessageDialog(
                    this, "Mensaje original: " + descifrado);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Ingrese un numero valido.");
        }
    }

    // Instrucciones
    private void mostrarInstrucciones() {

        JOptionPane.showMessageDialog(
                this,
                "INSTRUCCIONES DE CIPHER QUEST\n\n"
                + "1. Inicia el Nivel 1 con cifrado Cesar.\n"
                + "2. Juega los niveles 2 y 3 con Vigenere.\n"
                + "3. Descifra los mensajes secretos.\n"
                + "4. Escribe PISTA para recibir ayuda.\n"
                + "5. Cada nivel tiene tres intentos.\n"
                + "6. Puedes cifrar y descifrar mensajes.\n"
                + "7. Consulta las debilidades de los metodos.\n"
                + "8. Gana puntos al resolver los retos.\n"
                + "9. Puedes reiniciar la puntuacion.");
    }

    // Puntuacion general
    private void mostrarPuntuacion() {

        JOptionPane.showMessageDialog(
                this,
                "PUNTUACION GENERAL\n\n"
                + "Puntos acumulados: "
                + puntuacionTotal);
    }

    // Debilidades Cesar
    private void mostrarDebilidadesCesar() {

        JOptionPane.showMessageDialog(
                this,
                "DEBILIDADES DEL CIFRADO CESAR\n\n"
                + "1. Solo utiliza 25 desplazamientos posibles.\n\n"
                + "2. Puede descubrirse probando diferentes claves.\n\n"
                + "3. Conserva la frecuencia de las letras.\n\n"
                + "4. No es adecuado para proteger informacion importante.\n\n"
                + "Es un metodo sencillo que sirve para aprender "
                + "los principios del cifrado.");
    }

    // Reiniciar juego
    private void reiniciarJuego() {

        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas reiniciar el juego y poner tu puntuacion en cero?",
                "Reiniciar juego",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {

            puntuacionTotal = 0;

            JOptionPane.showMessageDialog(
                    this,
                    "El juego se ha reiniciado."
                    + "\nLa puntuacion total es cero."
                    + "\nLos tres niveles estan disponibles nuevamente.");
        }
    }

    // Salir
    private void salirJuego() {

        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas salir de Cipher Quest?",
                "Salir",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gracias por jugar CIPHER QUEST.\n"
                    + "Puntuacion final: " + puntuacionTotal);

            System.exit(0);
        }
    }

    // Metodo principal
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new CipherQuest().setVisible(true);
        });
    }
}