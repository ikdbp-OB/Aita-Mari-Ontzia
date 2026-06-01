package view;

import javax.swing.*;
import java.awt.*;

public class VistaInicio extends JFrame {
    private JButton btnMedicos, btnVoluntarios, btnBarcos, btnFicha, btnRescates, btnRescatados, btnRutas, btnTratamientos, btnSalir, btnVolver;

    public JButton getBtnMedicos() { return btnMedicos; }
    public JButton getBtnVoluntarios() { return btnVoluntarios; }
    public JButton getBtnBarcos() { return btnBarcos; }
    public JButton getBtnFichaMedica() { return btnFicha; }
    public JButton getBtnRescates() { return btnRescates; }
    public JButton getBtnRescatados() { return btnRescatados; }
    public JButton getBtnRutas() { return btnRutas; }
    public JButton getBtnTratamientos() { return btnTratamientos; }
    public JButton getBtnSalir() { return btnSalir; }
    public JButton getBtnVolver() { return btnVolver; }

    public VistaInicio() {
        super("Inicio");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout(0, 0));
        
        JLabel lblHeader = new JLabel("Menú Principal Aita Mari");
        lblHeader.setHorizontalAlignment(SwingConstants.CENTER);
        lblHeader.setFont(new Font("Tahoma", Font.BOLD, 16));
        getContentPane().add(lblHeader, BorderLayout.NORTH);
        
        JPanel southPanel = new JPanel();
        getContentPane().add(southPanel, BorderLayout.SOUTH);
        
        btnVolver = new JButton("Volver");
        southPanel.add(btnVolver);
        
        btnSalir = new JButton("Salir");
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setBackground(Color.RED);
        southPanel.add(btnSalir);
        
        JPanel gridPanel = new JPanel();
        getContentPane().add(gridPanel, BorderLayout.CENTER);
        gridPanel.setLayout(new GridLayout(4, 2, 15, 15));
        
        btnMedicos = new JButton("Medicos");
        btnVoluntarios = new JButton("Voluntarios");
        btnBarcos = new JButton("Barcos");
        btnFicha = new JButton("Ficha Medica");
        btnRescates = new JButton("Rescates");
        btnRescatados = new JButton("Rescatados");
        btnRutas = new JButton("Rutas");
        btnTratamientos = new JButton("Tratamientos");

        gridPanel.add(btnMedicos);
        gridPanel.add(btnVoluntarios);
        gridPanel.add(btnBarcos);
        gridPanel.add(btnFicha);
        gridPanel.add(btnRescates);
        gridPanel.add(btnRescatados);
        gridPanel.add(btnRutas);
        gridPanel.add(btnTratamientos);
    }
}