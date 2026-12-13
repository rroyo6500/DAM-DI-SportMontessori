package net.rroyo.sportmontessori.view;

import net.rroyo.sportmontessori.enums.CuotaTypes;
import net.rroyo.sportmontessori.model.Socio;
import net.rroyo.sportmontessori.utils.GridBuilder;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SociosPanel extends JPanel {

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
            new String[]{"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"},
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
        GridBuilder gb = new GridBuilder(formPanel, 6, 4);
        gb.getConstraints().fill = GridBagConstraints.HORIZONTAL;
        gb.getConstraints().insets = new Insets(5, 5, 5, 5);
        gb.getConstraints().anchor = GridBagConstraints.WEST;
        {

            gb.add(new JLabel("Nombre:"), 0, 0);
            gb.add(fNombre, 1, 0, 2, 1);

            gb.add(new JLabel("Apellidos:"), 3, 0);
            gb.add(fApellidos, 4, 0, 2, 1);

            gb.add(new JLabel("Teléfono:"), 0, 1);
            gb.add(fTelefono, 1, 1, 2, 1);

            gb.add(new JLabel("Edad:"), 2, 1);
            gb.add(fEdad, 3, 1, 2, 1);

            gb.add(new JLabel("Cuota:"), 0, 2);
            gb.add(cbCuota, 1,2 ,2 ,1);

            JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));

            botones.add(bAlta);
            botones.add(bModificar);
            botones.add(bEliminar);
            botones.add(bLimpiar);
            gb.add(botones, 0, 3, 4, 1);

            tabla.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
            tabla.setFillsViewportHeight(true);

            add(formPanel, BorderLayout.NORTH);
            add(new JScrollPane(tabla), BorderLayout.CENTER);
        }

    }


    public String getfNombre() {
        return fNombre.getText().trim();
    }

    public String getApellidos() {
        return fApellidos.getText().trim();
    }

    public String getTelefono() {
        return fTelefono.getText().trim();
    }

    public String getEdad() {
        return fEdad.getText().trim();
    }

    public CuotaTypes getCuota() {
        return (CuotaTypes) cbCuota.getSelectedItem();
    }

    public JButton getAltaButton() {
        return bAlta;
    }

    public JButton getModificarButton() {
        return bModificar;
    }

    public JButton getEliminarButton() {
        return bEliminar;
    }

    public JTable getTabla() {
        return tabla;
    }

    public int getSocioSeleccionadoId() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return -1;

        fila = tabla.convertRowIndexToModel(fila);
        return (int) dtm.getValueAt(fila, 0);
    }

    public void mostrarSocios(List<Socio> socios) {
        dtm.setRowCount(0);

        for (Socio socio : socios) {
            dtm.addRow(new Object[]{
                    socio.getId(), socio.getNombre(), socio.getApellidos(),
                    socio.getTelefono(), socio.getEdad(), socio.getCuotaType()
            });
        }
    }

    public void cargarFormulario(Socio socio) {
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
}
