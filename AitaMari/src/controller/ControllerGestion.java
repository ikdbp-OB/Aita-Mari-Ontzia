package controller;

import java.util.List;
import javax.swing.JOptionPane;
import repositorios.RepoGeneral;
import view.*;

public class ControllerGestion {
    private VistaGestion vista;
    private String tablaDestino;

    public ControllerGestion(VistaGestion vista, String tabla) {
        this.vista = vista;
        this.tablaDestino = tabla;

        // ACCIÓN ELIMINAR
        this.vista.getBtnEliminar().addActionListener(e -> {
            int fila = vista.getTabla().getSelectedRow();
            if (fila != -1) {
                String id = String.valueOf(vista.getModelo().getValueAt(fila, 0));
                String columna = vista.getModelo().getColumnName(0);
                
                RepoGeneral.borrarRegistro(tablaDestino, columna, id);
                cargarDatos();
            } else {
                JOptionPane.showMessageDialog(vista, "Selecciona una fila primero");
            }
        });

        this.vista.getBtnInsertar().addActionListener(e -> abrirVentana("Insertar"));
        this.vista.getBtnActualizar().addActionListener(e -> abrirVentana("Actualizar"));
        
        this.vista.getBtnVolver().addActionListener(e -> vista.dispose());
        
        cargarDatos();
    }

    public void cargarDatos() {
        vista.getModelo().setRowCount(0);
        List<Object[]> lista = RepoGeneral.obtenerDatosTabla(tablaDestino);
        for (Object[] fila : lista) {
            vista.getModelo().addRow(fila);
        }
    }

    private void abrirVentana(String tipo) {
        String t = tablaDestino.toLowerCase();
        if (tipo.equals("Insertar")) {
            if (t.equals("barco")) new InsertarBarco().setVisible(true);
            else if (t.equals("médico")) new InsertarMedico().setVisible(true);
            else if (t.equals("voluntario")) new InsertarVoluntario().setVisible(true);
            else if (t.equals("rescate")) new InsertarRescate().setVisible(true);
            else if (t.equals("rescatado")) new InsertarRescatado().setVisible(true);
            else if (t.equals("ruta")) new InsertarRuta().setVisible(true);
            else if (t.equals("fichamédica")) new InsertarFichaMedica().setVisible(true);
            else if (t.equals("tratamiento")) new InsertarTratamiento().setVisible(true);
        } else {
            if (t.equals("barco")) new ActualizarBarco().setVisible(true);
            else if (t.equals("médico")) new ActualizarMedico().setVisible(true);
            else if (t.equals("voluntario")) new ActualizarVoluntario().setVisible(true);
            else if (t.equals("rescate")) new ActualizarRescate().setVisible(true);
            else if (t.equals("rescatado")) new ActualizarRescatado().setVisible(true);
            else if (t.equals("ruta")) new ActualizarRuta().setVisible(true);
            else if (t.equals("fichamédica")) new ActualizarFichaMedica().setVisible(true);
            else if (t.equals("tratamiento")) new ActualizarTratamiento().setVisible(true);
        }
    }

    public void iniciar() {
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
}