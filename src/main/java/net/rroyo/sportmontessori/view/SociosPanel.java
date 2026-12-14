package net.rroyo.sportmontessori.view;

import net.rroyo.sportmontessori.enums.CuotaTypes;
import net.rroyo.sportmontessori.events.EventHandler;
import net.rroyo.sportmontessori.events.EventSocios;
import net.rroyo.sportmontessori.model.Socio;
import net.rroyo.sportmontessori.utils.GridBuilder;
import net.rroyo.sportmontessori.utils.LogWindow;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SociosPanel extends JPanel {

    private int idCounter = 0;
    private final List<Socio> socios = new ArrayList<>();
    private Socio selectedSocio = null;

    private final JTextField fNombre = new JTextField(20);
    private final JTextField fApellidos = new JTextField(40);
    private final JTextField fTelefono = new JTextField(9);
    private final JTextField fEdad = new JTextField(3);
    private final JComboBox<CuotaTypes> cbCuota = new JComboBox<>(CuotaTypes.values());

    private final JButton bAlta = new JButton("Dar de Alta");
    private final JButton bModificar = new JButton("Modificar");
    private final JButton bEliminar = new JButton("Eliminar");
    private final JButton bLimpiar = new JButton("Limpiar Campos");

    private final DefaultTableModel dtm = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"},
            0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabla = new JTable(dtm);

    public SociosPanel() {
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel  = new JPanel();
        formPanel.setBorder(BorderFactory.createTitledBorder("Formulario de Socios"));
        GridBuilder gb = new GridBuilder(formPanel, 10, 4);
        gb.getConstraints().fill = GridBagConstraints.HORIZONTAL;
        gb.getConstraints().insets = new Insets(5, 5, 5, 5);
        gb.getConstraints().anchor = GridBagConstraints.WEST;
        {

            gb.add(new JLabel("Nombre:"), 0, 0);
            gb.add(fNombre, 1, 0, 4, 1);

            gb.add(new JLabel("Apellidos:"), 5, 0);
            gb.add(fApellidos, 6, 0, 4, 1);

            gb.add(new JLabel("Teléfono:"), 0, 1);
            gb.add(fTelefono, 1, 1, 4, 1);

            gb.add(new JLabel("Edad:"), 5, 1);
            gb.add(fEdad, 6, 1, 4, 1);

            gb.add(new JLabel("Cuota:"), 0, 2, 2, 1);
            gb.add(cbCuota, 2,2 ,8 ,1);

            JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER));

            botones.add(bAlta);
            botones.add(bModificar);
            botones.add(bEliminar);
            botones.add(bLimpiar);
            gb.add(botones, 0, 3, 10, 1);

            tabla.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
            tabla.setFillsViewportHeight(true);

            add(formPanel, BorderLayout.NORTH);
            add(new JScrollPane(tabla), BorderLayout.CENTER);
        }

        init();
    }

    private void init() {
        bAlta.addActionListener(e -> {
            String nombre = getNombre();
            String apellidos = getApellidos();
            String telefono = getTelefono();
            String edadS = getEdad();
            CuotaTypes cuotaType = getCuota();

            if (!checkFormCompletion(false, nombre, apellidos, telefono, edadS)) return;
            int edad = Integer.parseInt(edadS);

            Socio socio = new Socio(idCounter,
                    nombre, apellidos, telefono, edad, cuotaType);
            idCounter++;

            socios.add(socio);
            mostrarSocios(socios);

            EventHandler.send(new EventSocios("AltaSocio", this, socios));
        });

        bModificar.addActionListener(e -> {
            if (selectedSocio == null) return;

            String nombre = getNombre();
            String apellidos = getApellidos();
            String telefono = getTelefono();
            String edadS = getEdad();
            CuotaTypes cuotaType = getCuota();

            if (!checkFormCompletion(true, nombre, apellidos, telefono, edadS)) return;
            int edad = Integer.parseInt(edadS);

            Socio socio = new Socio(selectedSocio.getId(),
                    nombre, apellidos, telefono, edad, cuotaType);

            EventHandler.send(new EventSocios("ModificarSocio", this,
                    socios));

            socios.set(tabla.getSelectedRow(), socio);
            mostrarSocios(socios);
        });

        bEliminar.addActionListener(e -> {
            EventHandler.send(new EventSocios("EliminarSocio", this,
                    socios));
            socios.remove(tabla.getSelectedRow());
            mostrarSocios(socios);

        });

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = tabla.getSelectedRow();
                if (row < 0) return;
                Socio socio = socios.get(row);
                selectedSocio = socio;
                cargarFormulario(socio);
            }
        });

        bLimpiar.addActionListener(e -> {
            limpiarFormulario();
        });
    }

    private String getNombre() {
        return fNombre.getText().trim();
    }

    private String getApellidos() {
        return fApellidos.getText().trim();
    }

    private String getTelefono() {
        return fTelefono.getText().trim();
    }

    private String getEdad() {
        return fEdad.getText().trim();
    }

    private CuotaTypes getCuota() {
        return (CuotaTypes) cbCuota.getSelectedItem();
    }

    public void mostrarSocios() {
        mostrarSocios(socios);
    }

    private void mostrarSocios(List<Socio> socios) {
        dtm.setRowCount(0);

        for (Socio socio : socios) {
            dtm.addRow(socio.toArray());
        }
    }

    private void cargarFormulario(Socio socio) {
        if (socio == null) return;

        fNombre.setText(socio.getNombre());
        fApellidos.setText(socio.getApellidos());
        fTelefono.setText(socio.getTelefono());
        fEdad.setText(String.valueOf(socio.getEdad()));
        cbCuota.setSelectedItem(socio.getCuotaType());
    }

    public void limpiarFormulario() {
        fNombre.setText("");
        fApellidos.setText("");
        fTelefono.setText("");
        fEdad.setText("");
        cbCuota.setSelectedIndex(0);
        tabla.clearSelection();
    }

    public List<Socio> getSocios() {
        return socios;
    }

    private boolean checkFormCompletion(boolean modify, String nombre, String apellidos, String telefono, String edadS) {
        int edad = edadS.matches("^[0-9]{1,3}$")? Integer.parseInt(edadS) : -1;

        if (nombre.isEmpty()) LogWindow.warn("El campo 'Nombre' no puede estar vacio.");
        if (apellidos.isEmpty()) LogWindow.warn("El campo 'Apellidos' no puede estar vacio");
        if (!telefono.matches("^[0-9]{9}$")) LogWindow.
                warn("El campo 'Telefono' debe contener un numero de telefono valido (XXX XX XX XX)");
        if (edad < 0 || edad > 120) LogWindow.warn("El campo 'Edad' debe contener un valor numerico valido dentro del rango (0 - 120)");

        if (!modify) {
            String nombreCompleto = nombre + ' ' + apellidos;
            for (Socio s : socios) {
                if (nombreCompleto.equals(s.toString()) || telefono.equals(s.getTelefono()))
                    LogWindow.warn("El 'Socio' introducido ya existe.");
            }
        }

        return true;
    }
}
