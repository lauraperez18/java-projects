import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

/**
 * Calculadora Kuromi
 * Calculadora completa en Java Swing con diseño inspirado en Kuromi
 * (negro, rosa chicle y morado, con un moño decorativo).
 */
public class CalculadoraKuromi extends JFrame {

    // Paleta Kuromi
    private static final Color NEGRO_KURO      = new Color(24, 20, 28);
    private static final Color MORADO_OSCURO   = new Color(45, 30, 60);
    private static final Color MORADO_MEDIO    = new Color(90, 55, 120);
    private static final Color ROSA_CHICLE     = new Color(255, 105, 180);
    private static final Color ROSA_CLARO      = new Color(255, 182, 213);
    private static final Color BLANCO_HUESO    = new Color(245, 240, 245);
    private static final Color GRIS_BOTON      = new Color(60, 50, 68);

    private JTextField pantalla;
    private JLabel etiquetaOperacion;

    private double valorActual = 0;
    private double valorAnterior = 0;
    private String operadorPendiente = null;
    private boolean iniciarNuevoNumero = true;
    private boolean errorEstado = false;

    public CalculadoraKuromi() {
        super("Calculadora Kuromi 🖤💜");
        configurarVentana();
        JPanel panelPrincipal = crearPanelPrincipal();
        add(panelPrincipal);
        setVisible(true);
    }

    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 560);
        setMinimumSize(new Dimension(340, 520));
        setLocationRelativeTo(null);
        getContentPane().setBackground(NEGRO_KURO);
        setResizable(true);
    }

    private JPanel crearPanelPrincipal() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(NEGRO_KURO);
        panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        panel.add(crearEncabezado(), BorderLayout.NORTH);
        panel.add(crearPantalla(), BorderLayout.CENTER);
        panel.add(crearPanelBotones(), BorderLayout.SOUTH);

        return panel;
    }

    // ---------- ENCABEZADO CON MOÑO DECORATIVO ----------
    private JPanel crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(NEGRO_KURO);

        JPanel contenedorMono = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        contenedorMono.setBackground(NEGRO_KURO);

        PanelMono mono = new PanelMono();
        mono.setPreferredSize(new Dimension(40, 30));

        JLabel titulo = new JLabel("KUROMI CALC");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        titulo.setForeground(ROSA_CHICLE);

        contenedorMono.add(mono);
        contenedorMono.add(titulo);

        JLabel subtitulo = new JLabel("mischievous math ✨", SwingConstants.CENTER);
        subtitulo.setFont(new Font("SansSerif", Font.ITALIC, 12));
        subtitulo.setForeground(MORADO_MEDIO.brighter());

        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setBackground(NEGRO_KURO);
        contenedorMono.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        wrapper.add(contenedorMono);
        wrapper.add(subtitulo);

        encabezado.add(wrapper, BorderLayout.CENTER);
        return encabezado;
    }

    /** Dibuja un pequeño moño de Kuromi con forma de mariposa/moño en rosa y negro */
    private class PanelMono extends JPanel {
        PanelMono() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int cx = w / 2;
            int cy = h / 2;

            g2.setColor(ROSA_CHICLE);
            // Ala izquierda
            Polygon izq = new Polygon();
            izq.addPoint(cx, cy);
            izq.addPoint(cx - w / 2, cy - h / 2);
            izq.addPoint(cx - w / 2, cy + h / 2);
            g2.fillPolygon(izq);

            // Ala derecha
            Polygon der = new Polygon();
            der.addPoint(cx, cy);
            der.addPoint(cx + w / 2, cy - h / 2);
            der.addPoint(cx + w / 2, cy + h / 2);
            g2.fillPolygon(der);

            // Centro negro del moño
            g2.setColor(NEGRO_KURO);
            int nudoW = w / 5;
            int nudoH = h / 3;
            g2.fillOval(cx - nudoW / 2, cy - nudoH / 2, nudoW, nudoH);
        }
    }

    // ---------- PANTALLA ----------
    private JPanel crearPantalla() {
        JPanel contenedor = new JPanel();
        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
        contenedor.setBackground(MORADO_OSCURO);
        contenedor.setBorder(new CompoundBorder(
                new LineBorder(ROSA_CHICLE, 2, true),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        etiquetaOperacion = new JLabel(" ");
        etiquetaOperacion.setFont(new Font("Consolas", Font.PLAIN, 14));
        etiquetaOperacion.setForeground(ROSA_CLARO);
        etiquetaOperacion.setAlignmentX(Component.RIGHT_ALIGNMENT);
        etiquetaOperacion.setHorizontalAlignment(SwingConstants.RIGHT);

        pantalla = new JTextField("0");
        pantalla.setEditable(false);
        pantalla.setHorizontalAlignment(JTextField.RIGHT);
        pantalla.setFont(new Font("Consolas", Font.BOLD, 38));
        pantalla.setForeground(BLANCO_HUESO);
        pantalla.setBackground(MORADO_OSCURO);
        pantalla.setBorder(null);
        pantalla.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        contenedor.add(etiquetaOperacion);
        contenedor.add(Box.createVerticalStrut(4));
        contenedor.add(pantalla);

        return contenedor;
    }

    // ---------- BOTONES ----------
    private JPanel crearPanelBotones() {
        JPanel panelBotones = new JPanel(new GridLayout(5, 4, 10, 10));
        panelBotones.setBackground(NEGRO_KURO);

        String[][] filas = {
                {"C", "⌫", "%", "÷"},
                {"7", "8", "9", "×"},
                {"4", "5", "6", "−"},
                {"1", "2", "3", "+"},
                {"±", "0", ".", "="}
        };

        for (String[] fila : filas) {
            for (String texto : fila) {
                panelBotones.add(crearBoton(texto));
            }
        }

        return panelBotones;
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 20));
        boton.setFocusPainted(false);
        boton.setBorder(new LineBorder(MORADO_MEDIO, 1, true));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boolean esOperador = "÷×−+=".contains(texto);
        boolean esFuncion = texto.equals("C") || texto.equals("⌫") || texto.equals("%") || texto.equals("±");

        if (esOperador) {
            boton.setBackground(ROSA_CHICLE);
            boton.setForeground(NEGRO_KURO);
        } else if (esFuncion) {
            boton.setBackground(MORADO_MEDIO);
            boton.setForeground(BLANCO_HUESO);
        } else {
            boton.setBackground(GRIS_BOTON);
            boton.setForeground(BLANCO_HUESO);
        }

        Color colorBase = (Color) boton.getBackground();
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(colorBase.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(colorBase);
            }
        });

        boton.addActionListener(this::manejarClicBoton);
        return boton;
    }

    // ---------- LÓGICA DE LA CALCULADORA ----------
    private void manejarClicBoton(ActionEvent e) {
        String comando = ((JButton) e.getSource()).getText();

        if (errorEstado && !comando.equals("C")) {
            return;
        }

        switch (comando) {
            case "0": case "1": case "2": case "3": case "4":
            case "5": case "6": case "7": case "8": case "9":
                ingresarDigito(comando);
                break;
            case ".":
                ingresarPunto();
                break;
            case "C":
                limpiarTodo();
                break;
            case "⌫":
                borrarUltimo();
                break;
            case "±":
                cambiarSigno();
                break;
            case "%":
                aplicarPorcentaje();
                break;
            case "÷": case "×": case "−": case "+":
                establecerOperador(comando);
                break;
            case "=":
                calcularResultado();
                break;
        }
    }

    private void ingresarDigito(String digito) {
        if (iniciarNuevoNumero) {
            pantalla.setText(digito.equals("0") ? "0" : digito);
            iniciarNuevoNumero = false;
        } else {
            if (pantalla.getText().equals("0")) {
                pantalla.setText(digito);
            } else {
                pantalla.setText(pantalla.getText() + digito);
            }
        }
    }

    private void ingresarPunto() {
        if (iniciarNuevoNumero) {
            pantalla.setText("0.");
            iniciarNuevoNumero = false;
        } else if (!pantalla.getText().contains(".")) {
            pantalla.setText(pantalla.getText() + ".");
        }
    }

    private void limpiarTodo() {
        valorActual = 0;
        valorAnterior = 0;
        operadorPendiente = null;
        iniciarNuevoNumero = true;
        errorEstado = false;
        pantalla.setText("0");
        etiquetaOperacion.setText(" ");
    }

    private void borrarUltimo() {
        if (iniciarNuevoNumero) return;
        String texto = pantalla.getText();
        if (texto.length() <= 1) {
            pantalla.setText("0");
            iniciarNuevoNumero = true;
        } else {
            pantalla.setText(texto.substring(0, texto.length() - 1));
        }
    }

    private void cambiarSigno() {
        double valor = obtenerValorPantalla();
        valor = -valor;
        pantalla.setText(formatearNumero(valor));
    }

    private void aplicarPorcentaje() {
        double valor = obtenerValorPantalla();
        valor = valor / 100.0;
        pantalla.setText(formatearNumero(valor));
        iniciarNuevoNumero = true;
    }

    private void establecerOperador(String operador) {
        if (operadorPendiente != null && !iniciarNuevoNumero) {
            calcularResultado();
        }
        valorAnterior = obtenerValorPantalla();
        operadorPendiente = operador;
        etiquetaOperacion.setText(formatearNumero(valorAnterior) + " " + operador);
        iniciarNuevoNumero = true;
    }

    private void calcularResultado() {
        if (operadorPendiente == null) return;

        valorActual = obtenerValorPantalla();
        double resultado;

        try {
            switch (operadorPendiente) {
                case "+":
                    resultado = valorAnterior + valorActual;
                    break;
                case "−":
                    resultado = valorAnterior - valorActual;
                    break;
                case "×":
                    resultado = valorAnterior * valorActual;
                    break;
                case "÷":
                    if (valorActual == 0) {
                        mostrarError("Error: ÷0");
                        return;
                    }
                    resultado = valorAnterior / valorActual;
                    break;
                default:
                    return;
            }

            etiquetaOperacion.setText(formatearNumero(valorAnterior) + " " + operadorPendiente + " " + formatearNumero(valorActual) + " =");
            pantalla.setText(formatearNumero(resultado));
            operadorPendiente = null;
            iniciarNuevoNumero = true;

        } catch (Exception ex) {
            mostrarError("Error");
        }
    }

    private void mostrarError(String mensaje) {
        pantalla.setText(mensaje);
        errorEstado = true;
        operadorPendiente = null;
        iniciarNuevoNumero = true;
    }

    private double obtenerValorPantalla() {
        try {
            return Double.parseDouble(pantalla.getText());
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    private String formatearNumero(double numero) {
        if (numero == Math.floor(numero) && !Double.isInfinite(numero) && Math.abs(numero) < 1e15) {
            return String.valueOf((long) numero);
        }
        String texto = String.valueOf(numero);
        if (texto.length() > 12) {
            texto = String.format("%.6g", numero);
        }
        return texto;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(CalculadoraKuromi::new);
    }
}
