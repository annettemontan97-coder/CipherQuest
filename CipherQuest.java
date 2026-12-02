import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class CipherQuest extends JFrame {

    private int puntuacionTotal = 0;
    private final Color fondo = new Color(20, 20, 30);
    private final Color botonColor = new Color(55, 55, 80);
    private final Color acento = new Color(0, 180, 220);

    public CipherQuest() {
        setTitle("CIPHER QUEST - JUEGOS DE RETOS CRIPTOGRÁFICOS");
        setSize(600, 780);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        crearInterfaz();
    }

    private void crearInterfaz() {
        JPanel panel = new JPanel();
        panel.setBackground(fondo);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));

        JLabel titulo = new JLabel("CIPHER QUEST");
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setForeground(acento);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("JUEGOS DE RETOS CRIPTOGRÁFICOS");
        subtitulo.setForeground(Color.WHITE);
        subtitulo.setFont(new Font("Arial", Font.BOLD, 14));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(titulo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(subtitulo);
        panel.add(Box.createVerticalStrut(25));

        agregarBoton(panel, "Iniciar juego - Nivel 1", this::nivel1);
        agregarBoton(panel, "Cifrar mensaje - Cesar", this::cifrarCesar);
        agregarBoton(panel, "Descifrar mensaje - Cesar", this::descifrarCesar);
        agregarBoton(panel, "Instrucciones", this::instrucciones);
        agregarBoton(panel, "Ver puntuacion", this::verPuntuacion);
        agregarBoton(panel, "Debilidades del cifrado Cesar", this::debilidadesCesar);
        agregarBoton(panel, "Jugar Nivel 2 - Vigenere", () -> sumarPuntos(Vigenere.jugarNivel2(this)));
        agregarBoton(panel, "Jugar Nivel 3 - Vigenere", () -> sumarPuntos(Vigenere.jugarNivel3(this)));
        agregarBoton(panel, "Cifrar mensaje - Vigenere", () -> Vigenere.cifrarMensaje(this));
        agregarBoton(panel, "Descifrar mensaje - Vigenere", () -> Vigenere.descifrarMensaje(this));
        agregarBoton(panel, "Debilidades del cifrado Vigenere", () -> Vigenere.mostrarDebilidades(this));
        agregarBoton(panel, "Reiniciar juego", this::reiniciar);
        agregarBoton(panel, "Salir", () -> System.exit(0));

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(fondo);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll);
    }

    private void agregarBoton(JPanel panel, String texto, Runnable accion) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setBackground(botonColor);
        boton.setFocusPainted(false);
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.setMaximumSize(new Dimension(480, 42));
        boton.setPreferredSize(new Dimension(480, 42));
        boton.setBorder(BorderFactory.createLineBorder(acento));
        boton.addActionListener(e -> accion.run());
        panel.add(boton);
        panel.add(Box.createVerticalStrut(10));
    }

    private void sumarPuntos(int puntos) {
        puntuacionTotal += puntos;
    }

    // NIVEL 1: CESAR ALEATORIO

    private void nivel1() {
        String[][] retos = {
            {"HOLA", "Es un saludo.", "Tiene cuatro letras.", "Comienza con H."},
            {"GATO", "Es un animal doméstico.", "Tiene cuatro letras.", "Maúlla."},
            {"LUNA", "Se observa en el cielo.", "Tiene cuatro letras.", "Aparece de noche."},
            {"CLAVE", "Protege información.", "Tiene cinco letras.", "Permite acceder a una cuenta."},
            {"MUNDO", "Es donde vivimos.", "Tiene cinco letras.", "Tiene continentes y océanos."},
            {"SOL", "Es una estrella.", "Tiene tres letras.", "Nos da luz y calor."},
            {"LIBRO", "Contiene historias.", "Tiene cinco letras.", "Se puede leer."},
            {"PERRO", "Es un animal doméstico.", "Tiene cinco letras.", "Puede ladrar."}
        };

        String[] reto = retos[new Random().nextInt(retos.length)];
        jugarRetoCesar(reto);
    }

    private void jugarRetoCesar(String[] reto) {
        String respuesta = reto[0];
        String cifrado = cifrarCesar(respuesta, 3);
        int intentos = 3, pistas = 0;

        JOptionPane.showMessageDialog(this,
            "NIVEL 1 - CIFRADO CESAR\n\nDescifra: " + cifrado +
            "\nDesplazamiento: 3\nTienes 3 intentos.\nEscribe PISTA para obtener ayuda.");

        while (intentos > 0) {
            String entrada = JOptionPane.showInputDialog(this,
                "Mensaje: " + cifrado + "\nIntentos: " + intentos + "\nTu respuesta:");

            if (entrada == null) return;
            entrada = entrada.trim().toUpperCase();

            if (entrada.equals("PISTA")) {
                if (pistas < 3)
                    JOptionPane.showMessageDialog(this, reto[++pistas]);
                else
                    JOptionPane.showMessageDialog(this, "Ya utilizaste todas las pistas.");
                continue;
            }

            if (entrada.equals(respuesta)) {
                int puntos = 100 - pistas * 20;
                puntuacionTotal += puntos;
                JOptionPane.showMessageDialog(this, "¡Correcto!\nRespuesta: " +
                    respuesta + "\nPuntos obtenidos: " + puntos);
                return;
            }

            intentos--;
            if (intentos > 0)
                JOptionPane.showMessageDialog(this, "Incorrecto. Te quedan " + intentos + " intentos.");
        }

        JOptionPane.showMessageDialog(this, "Se terminaron tus intentos.\nRespuesta: " + respuesta);
    }

    // CIFRADO CESAR

    public static String cifrarCesar(String mensaje, int desplazamiento) {
        StringBuilder resultado = new StringBuilder();
        desplazamiento = ((desplazamiento % 26) + 26) % 26;

        for (char c : mensaje.toUpperCase().toCharArray()) {
            resultado.append(c >= 'A' && c <= 'Z'
                ? (char) ('A' + (c - 'A' + desplazamiento) % 26) : c);
        }
        return resultado.toString();
    }

    public static String descifrarCesar(String mensaje, int desplazamiento) {
        return cifrarCesar(mensaje, -desplazamiento);
    }

    private void cifrarCesar() {
        String mensaje = JOptionPane.showInputDialog(this, "Escribe el mensaje:");
        if (mensaje == null || mensaje.trim().isEmpty()) return;

        String dato = JOptionPane.showInputDialog(this, "Desplazamiento:");
        if (dato == null) return;

        try {
            int n = Integer.parseInt(dato);
            JOptionPane.showMessageDialog(this, "Mensaje cifrado:\n" + cifrarCesar(mensaje, n));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa un número válido.");
        }
    }

    private void descifrarCesar() {
        String mensaje = JOptionPane.showInputDialog(this, "Escribe el mensaje cifrado:");
        if (mensaje == null || mensaje.trim().isEmpty()) return;

        String dato = JOptionPane.showInputDialog(this, "Desplazamiento:");
        if (dato == null) return;

        try {
            int n = Integer.parseInt(dato);
            JOptionPane.showMessageDialog(this, "Mensaje descifrado:\n" + descifrarCesar(mensaje, n));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa un número válido.");
        }
    }

    // INFORMACIÓN DEL JUEGO

    private void instrucciones() {
        JOptionPane.showMessageDialog(this,
            "INSTRUCCIONES\n\n" +
            "Nivel 1: Cifrado Cesar.\n" +
            "Nivel 2: Cifrado Vigenere.\n" +
            "Nivel 3: Retos avanzados Vigenere.\n\n" +
            "Cada reto tiene 3 intentos.\n" +
            "Puedes pedir hasta 3 pistas.\n" +
            "Cada pista resta 20 puntos.");
    }

    private void verPuntuacion() {
        JOptionPane.showMessageDialog(this, "PUNTUACIÓN TOTAL: " + puntuacionTotal);
    }

    private void debilidadesCesar() {
        JOptionPane.showMessageDialog(this,
            "DEBILIDADES DEL CIFRADO CESAR\n\n" +
            "- Solo tiene 25 desplazamientos posibles.\n" +
            "- Puede romperse mediante fuerza bruta.\n" +
            "- Es vulnerable al análisis de frecuencias.\n" +
            "- No protege información importante.");
    }

    private void reiniciar() {
        int opcion = JOptionPane.showConfirmDialog(this,
            "¿Deseas reiniciar tu puntuación?",
            "Reiniciar", JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            puntuacionTotal = 0;
            JOptionPane.showMessageDialog(this, "Puntuación reiniciada.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CipherQuest().setVisible(true));
    }
}