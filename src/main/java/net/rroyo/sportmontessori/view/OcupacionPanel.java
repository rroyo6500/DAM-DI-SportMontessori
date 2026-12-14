package net.rroyo.sportmontessori.view;

import net.rroyo.sportmontessori.events.EventHandler;
import net.rroyo.sportmontessori.events.EventReservas;
import net.rroyo.sportmontessori.model.Actividad;
import net.rroyo.sportmontessori.model.Reserva;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class OcupacionPanel extends JPanel {

    private final JComboBox<Actividad> actividadCombo = new JComboBox<>(SportsMontessori.actividades.toArray(new Actividad[0]));
    private final JLabel porcentajeLabel = new JLabel("Ocupación: 0%", SwingConstants.CENTER);
    private final BarraVertical barra = new BarraVertical();
    private List<Reserva> reservas = new ArrayList<>();

    public OcupacionPanel() {
        setLayout(new BorderLayout(10, 10));

        JPanel selector = new JPanel();
        selector.add(new JLabel("Actividad:"));
        selector.add(actividadCombo);

        add(selector, BorderLayout.NORTH);
        add(barra, BorderLayout.CENTER);
        add(porcentajeLabel, BorderLayout.SOUTH);

        EventHandler.subscribe(EventReservas.class, "reservas", e -> {
            if (e.getData().length == 0 || !(e.getData()[0] instanceof List<?>)) {
                return;
            }

            List<?> datos = (List<?>) e.getData()[0];
            List<Reserva> reservasActualizadas = new ArrayList<>();

            for (Object dato : datos) {
                if (dato instanceof Reserva) {
                    reservasActualizadas.add((Reserva) dato);
                }
            }

            reservas = reservasActualizadas;
            actualizarOcupacionSeleccionada();
        });

        actividadCombo.addActionListener(e -> actualizarOcupacionSeleccionada());
        actualizarOcupacionSeleccionada();
    }

    public JComboBox<Actividad> getActividadCombo() {
        return actividadCombo;
    }

    public Actividad getActividadSeleccionada() {
        return (Actividad) actividadCombo.getSelectedItem();
    }

    private void actualizarOcupacionSeleccionada() {
        Actividad actividad = getActividadSeleccionada();
        if (actividad == null || actividad.getAforoMaximo() <= 0) {
            actualizarOcupacion(0);
            return;
        }

        int plazasOcupadas = 0;
        for (Reserva reserva : reservas) {
            if (actividad.equals(reserva.getActividad())) {
                plazasOcupadas += reserva.getPlazas();
            }
        }

        int porcentaje = (int) Math.round(
                100.0 * plazasOcupadas / actividad.getAforoMaximo()
        );
        actualizarOcupacion(porcentaje);
    }

    public void actualizarOcupacion(int porcentaje) {
        porcentaje = Math.max(0, Math.min(100, porcentaje));
        porcentajeLabel.setText("Ocupación: " + porcentaje + "%");
        barra.setPorcentajeObjetivo(porcentaje);
    }

    private static class BarraVertical extends JPanel {
        private static final int PASO = 2;

        private int porcentajeActual = 0;
        private int porcentajeObjetivo = 0;
        private final Timer timer;

        private BarraVertical() {
            setPreferredSize(new Dimension(220, 330));
            setBackground(new Color(245, 245, 245));

            timer = new Timer(15, e -> {
                if (porcentajeActual < porcentajeObjetivo) {
                    porcentajeActual = Math.min(porcentajeActual + PASO, porcentajeObjetivo);
                } else if (porcentajeActual > porcentajeObjetivo) {
                    porcentajeActual = Math.max(porcentajeActual - PASO, porcentajeObjetivo);
                }

                repaint();
                if (porcentajeActual == porcentajeObjetivo) ((Timer) e.getSource()).stop();
            });
        }

        private void setPorcentajeObjetivo(int porcentaje) {
            porcentajeObjetivo = porcentaje;
            if (!timer.isRunning()) timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int anchoBarra = 90;
            int altoBarra = Math.max(100, getHeight() - 50);
            int x = (getWidth() - anchoBarra) / 2;
            int y = 20;
            int altoRelleno = altoBarra * porcentajeActual / 100;

            g2.setColor(Color.LIGHT_GRAY);
            g2.fillRoundRect(x, y, anchoBarra, altoBarra, 18, 18);

            if (porcentajeActual < 40) {
                g2.setColor(new Color(65, 170, 90));
            } else if (porcentajeActual < 75) {
                g2.setColor(new Color(235, 170, 45));
            } else {
                g2.setColor(new Color(205, 65, 65));
            }

            g2.fillRoundRect(x, y + altoBarra - altoRelleno, anchoBarra, altoRelleno, 18, 18);
            g2.setColor(Color.DARK_GRAY);
            g2.drawRoundRect(x, y, anchoBarra, altoBarra, 18, 18);
            g2.drawString(porcentajeActual + "%", x + 28, y + altoBarra + 22);
            g2.dispose();
        }
    }

}
