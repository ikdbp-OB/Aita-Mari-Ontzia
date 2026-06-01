package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VistaGestion extends JFrame {
    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnInsertar, btnActualizar, btnEliminar, btnVolver;

    // ESTOS MÉTODOS SON OBLIGATORIOS
    public JButton getBtnInsertar() { return btnInsertar; }
    public JButton getBtnActualizar() { return btnActualizar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JButton getBtnVolver() { return btnVolver; }
    public JTable getTabla() { return tabla; }
    public DefaultTableModel getModelo() { return modelo; }

    public VistaGestion(String titulo, String[] columnas) {
        super(titulo);
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout(10, 10));

        modelo = new DefaultTableModel(null, columnas);
        tabla = new JTable(modelo);
        getContentPane().add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 10, 10));
        panelBotones.setPreferredSize(new Dimension(150, 0));

        btnInsertar = new JButton("Insertar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnVolver = new JButton("Volver");

        panelBotones.add(btnInsertar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);

        getContentPane().add(panelBotones, BorderLayout.EAST);
    }
}