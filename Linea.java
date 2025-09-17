package Lineaa;

import javax.swing.*;
import java.awt.*;

public class Linea extends JPanel {

    private String[] generaciones = {
        "1ª Generación (40–50)\nSistemas por lotes.\nTarjetas perforadas.",
        "2ª Generación (50–60)\nTransistores.\nPrimeros sistemas multiprogramados.",
       " ",
        "3ª Generación (60–70)\nMultiprogramación.\nSistemas más eficientes.",
        "4ª Generación (70–80)\nMicroprocesadores.\nInicio de las PC.",
        "5ª Generación (80–90)\nMS-DOS, MacOS.\nInterfaces gráficas.",
        "6ª Generación (90–2000)\nWindows 95/98.\nInternet y redes.",
        "7ª Generación (2000–2010)\nLinux, Windows XP.\nExpansión de la web.",
        "8ª Generación (2010–2020)\nAndroid, iOS.\nBoom de smartphones.",
        "9ª Generación (2020–Hoy)\nNube e IA.\nSistemas inteligentes."
    };

    public Linea() {
        setPreferredSize(new Dimension(1500, 400)); // Panel más ancho para scroll
        setBackground(new Color(240, 248, 255));    // Fondo azul claro
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Línea principal
        g.setColor(Color.RED);
        g.drawLine(50, 200, getWidth() - 50, 200);

        // Fuente para los títulos
        g.setFont(new Font("Arial", Font.BOLD, 14));

        int x = 100; // posición inicial
        for (String evento : generaciones) {
            String[] partes = evento.split("\n");

            // Punto amarillo
            g.setColor(Color.ORANGE);
            g.fillOval(x - 5, 195, 10, 10);

            // Título arriba
            g.setColor(Color.BLUE);
            g.drawString(partes[0], x - 40, 180);

            // Descripción abajo
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.PLAIN, 12));
            for (int i = 1; i < partes.length; i++) {
                g.drawString(partes[i], x - 40, 220 + (i - 1) * 15);
            }

            x += 160; // separación entre generaciones
        }
    }

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Línea del Tiempo de los SO");

        // Panel de la línea del tiempo
        Linea panel = new Linea();

        // Scroll horizontal
        JScrollPane scroll = new JScrollPane(panel);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

        ventana.add(scroll);
        ventana.setSize(800, 400);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}
