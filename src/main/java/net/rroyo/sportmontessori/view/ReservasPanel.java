package net.rroyo.sportmontessori.view;

import net.rroyo.sportmontessori.events.EventHandler;
import net.rroyo.sportmontessori.events.EventReservas;
import net.rroyo.sportmontessori.events.EventSocios;
import net.rroyo.sportmontessori.model.Actividad;
import net.rroyo.sportmontessori.model.Reserva;
import net.rroyo.sportmontessori.model.Socio;
import net.rroyo.sportmontessori.utils.LogWindow;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ReservasPanel extends JPanel {

    private final List<Reserva> reservas = new ArrayList<>();

    private final JComboBox<Socio> socioCombo = new JComboBox<>();
    private final JComboBox<Actividad> actividadCombo = new JComboBox<>(SportsMontessori.actividades.toArray(new Actividad[0]));
    private final JComboBox<String> diaCombo = new JComboBox<>(new String[]{
            "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    });
    private final JSpinner plazasSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
    private final JButton bReservar = new JButton("Reservar");
    private final JButton bEliminar = new JButton("Eliminar reserva seleccionada");
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"ID", "Socio", "Actividad", "Día", "Plazas"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabla = new JTable(tableModel);

    public ReservasPanel() {

        setLayout(new BorderLayout(10, 10));

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Nueva reserva"));

        socioCombo.setPreferredSize(new Dimension(150, 25));
        actividadCombo.setPreferredSize(new Dimension(120, 25));

        formulario.add(new JLabel("Socio:"));
        formulario.add(socioCombo);
        formulario.add(new JLabel("Actividad:"));
        formulario.add(actividadCombo);
        formulario.add(new JLabel("Día:"));
        formulario.add(diaCombo);
        formulario.add(new JLabel("Plazas:"));
        formulario.add(plazasSpinner);
        formulario.add(bReservar);

        JPanel inferior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inferior.add(bEliminar);

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFillsViewportHeight(true);

        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(inferior, BorderLayout.SOUTH);

        EventHandler.subscribe(EventSocios.class, e -> {
            mostrarSocios((List<Socio>) e.getData()[0]);
        });

        init();
    }

    private void init() {

        bReservar.addActionListener(e -> {
            Socio socio = getSocioSeleccionado();
            Actividad actividad = getActividadSeleccionada();
            String dia = getDiaSeleccionado();
            int plazas = getNumeroPlazas();

            if (socio == null || actividad == null || dia == null) {
                JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Reserva reserva = new Reserva(tabla.getRowCount(), socio, actividad, dia, plazas);
            reservas.add(reserva);
            EventHandler.send(new EventReservas("reservas", this, reservas));

            mostrarReservas(reservas);
        });

        bEliminar.addActionListener(e -> {
            int id = getReservaSeleccionadaId();
            if (id < 0) {
                LogWindow.warn("Selecciona una reserva de la tabla.");
                return;
            }

            reservas.removeIf(reserva -> reserva.getId() == id);
            EventHandler.send(new EventReservas("reservas", this, reservas));
            mostrarReservas(reservas);
        });

    }

    public Socio getSocioSeleccionado() {
        return (Socio) socioCombo.getSelectedItem();
    }

    public Actividad getActividadSeleccionada() {
        return (Actividad) actividadCombo.getSelectedItem();
    }

    public String getDiaSeleccionado() {
        return (String) diaCombo.getSelectedItem();
    }

    public int getNumeroPlazas() {
        return (Integer) plazasSpinner.getValue();
    }

    public JButton getbReservar() {
        return bReservar;
    }

    public JButton getbEliminar() {
        return bEliminar;
    }

    public JTable getTabla() {
        return tabla;
    }

    public int getReservaSeleccionadaId() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return -1;

        fila = tabla.convertRowIndexToModel(fila);
        return (int) tableModel.getValueAt(fila, 0);
    }

    public void mostrarSocios(java.util.List<Socio> socios) {
        Socio seleccionado = getSocioSeleccionado();
        socioCombo.removeAllItems();

        for (Socio socio : socios) {
            socioCombo.addItem(socio);
        }

        if (seleccionado != null && socios.contains(seleccionado)) {
            socioCombo.setSelectedItem(seleccionado);
        }
    }

    public void mostrarReservas(List<Reserva> reservas) {
        tableModel.setRowCount(0);

        for (Reserva reserva : reservas) {
            tableModel.addRow(new Object[]{
                    reserva.getId(), reserva.getSocio(), reserva.getActividad(),
                    reserva.getDia(), reserva.getPlazas()
            });
        }
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}
