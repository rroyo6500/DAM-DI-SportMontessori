package net.rroyo.sportmontessori.view;

import net.rroyo.sportmontessori.events.EventHandler;
import net.rroyo.sportmontessori.events.EventReservas;
import net.rroyo.sportmontessori.model.Reserva;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GraficaPanel extends JPanel {

    private final String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
    private int[] datos = new int[7];

    public GraficaPanel() {
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createTitledBorder("Reservas por día"));
        setPreferredSize(new Dimension(900, 400));

        EventHandler.subscribe(EventReservas.class, "reservas", e -> {
            List<Reserva> reservas = (List<Reserva>) e.getData()[0];

            int[] resultado = new int[dias.length];

            for (Reserva reserva : reservas) {
                for (int i = 0; i < dias.length; i++) {
                    if (dias[i].equals(reserva.getDia())) {
                        resultado[i]++;
                        break;
                    }
                }
            }

            updateData(resultado);
        });
    }

    public void updateData(int[] data) {
        datos = data.clone();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int izquierda = 55;
        int derecha = getWidth() - 25;
        int arriba = 35;
        int abajo = getHeight() - 45;
        int alto = abajo - arriba;
        int ancho = derecha - izquierda;
        int maximo = 1;

        for (int valor : datos) {
            maximo = Math.max(maximo, valor);
        }
        maximo++;

        g2.setColor(Color.GRAY);
        g2.drawLine(izquierda, arriba, izquierda, abajo);
        g2.drawLine(izquierda, abajo, derecha, abajo);
        g2.drawString("Reservas", 8, 20);

        int[] x = new int[dias.length];
        int[] y = new int[dias.length];

        for (int i = 0; i < dias.length; i++) {
            x[i] = izquierda + (ancho * i / (dias.length - 1));
            y[i] = abajo - (datos[i] * alto / maximo);

            g2.setColor(Color.DARK_GRAY);
            g2.drawString(dias[i], x[i] - 12, abajo + 20);
            g2.drawString(String.valueOf(datos[i]), x[i] - 4, y[i] - 10);
        }

        g2.setStroke(new BasicStroke(2.2f));
        g2.setColor(new Color(40, 110, 190));

        for (int i = 0; i < dias.length - 1; i++) {
            g2.drawLine(x[i], y[i], x[i + 1], y[i + 1]);
        }

        for (int i = 0; i < dias.length; i++) {
            g2.fillOval(x[i] - 5, y[i] - 5, 10, 10);
        }

        g2.dispose();

    }
}
