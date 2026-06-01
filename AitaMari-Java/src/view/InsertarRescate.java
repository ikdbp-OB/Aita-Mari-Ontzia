package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JSeparator;
import javax.swing.UIManager;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.SpinnerDateModel;
import java.util.Date;
import java.util.Calendar;

public class InsertarRescate extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldID;
	private JTextField textFieldApellido;
	private JTextField txtVol;
	private JTextField textField;
	private JTextField textField_2;
	private JTextField txtRut;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InsertarRescate frame = new InsertarRescate();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public InsertarRescate() {
		setTitle("Insertar datos (Rescate)");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 400, 462);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 1, 0, 0));

		JPanel panel = new JPanel();
		contentPane.add(panel);
		panel.setLayout(null);

		JPanel panelFooterBotones = new JPanel();
		panelFooterBotones.setBounds(0, 380, 374, 33);
		panel.add(panelFooterBotones);

		JButton btnVolver = new JButton("Volver");
		btnVolver.setBackground(UIManager.getColor("Button.background"));
		panelFooterBotones.add(btnVolver);

		JButton btnSalir = new JButton("Salir\r\n");
		btnSalir.setForeground(new Color(255, 255, 255));
		btnSalir.setBackground(new Color(220, 20, 60));
		panelFooterBotones.add(btnSalir);

		textFieldID = new JTextField();
		textFieldID.setBounds(246, 12, 86, 20);
		panel.add(textFieldID);
		textFieldID.setColumns(10);

		textFieldApellido = new JTextField();
		textFieldApellido.setColumns(10);
		textFieldApellido.setBounds(246, 81, 86, 20);
		panel.add(textFieldApellido);

		txtVol = new JTextField();
		txtVol.setColumns(10);
		txtVol.setBounds(246, 154, 86, 20);
		panel.add(txtVol);

		JLabel lblId = new JLabel("ID :");
		lblId.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblId.setBounds(47, 14, 46, 14);
		panel.add(lblId);

		JLabel lblNombre = new JLabel("Fecha y Hora :");
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNombre.setBounds(47, 46, 86, 17);
		panel.add(lblNombre);

		JLabel lblApellido = new JLabel("Ubicación :");
		lblApellido.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblApellido.setBounds(47, 82, 73, 17);
		panel.add(lblApellido);

		JLabel lblEdad = new JLabel("Medios :");
		lblEdad.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblEdad.setBounds(47, 120, 60, 14);
		panel.add(lblEdad);

		JLabel Contacto = new JLabel("Responsable (IDVol) :");
		Contacto.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Contacto.setBounds(47, 155, 142, 17);
		panel.add(Contacto);

		JLabel Genero = new JLabel("Numero de rescatados :");
		Genero.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Genero.setBounds(47, 188, 142, 14);
		panel.add(Genero);

		JButton btnInsertar = new JButton("Insertar");
		btnInsertar.setForeground(new Color(255, 255, 255));
		btnInsertar.setBackground(new Color(71, 190, 74));
		btnInsertar.setBounds(142, 333, 89, 23);
		panel.add(btnInsertar);

		JSeparator separator = new JSeparator();
		separator.setBounds(47, 367, 285, 2);
		panel.add(separator);
		
		JSpinner spinnerEdad_1 = new JSpinner();
		spinnerEdad_1.setModel(new SpinnerDateModel(new Date(1776981600000L), null, null, Calendar.DAY_OF_YEAR));
		spinnerEdad_1.setBounds(246, 43, 86, 20);
		panel.add(spinnerEdad_1);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(246, 118, 86, 20);
		panel.add(textField);
		
		JLabel lblEstadoRescatado = new JLabel("Estado Rescatado :");
		lblEstadoRescatado.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblEstadoRescatado.setBounds(47, 220, 142, 14);
		panel.add(lblEstadoRescatado);
		
		JLabel Genero_1_1 = new JLabel("Observaciones :");
		Genero_1_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Genero_1_1.setBounds(47, 251, 142, 14);
		panel.add(Genero_1_1);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(246, 249, 86, 20);
		panel.add(textField_2);
		
		JLabel lblIdRuta = new JLabel("ID Ruta :");
		lblIdRuta.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblIdRuta.setBounds(47, 282, 73, 14);
		panel.add(lblIdRuta);
		
		txtRut = new JTextField();
		txtRut.setColumns(10);
		txtRut.setBounds(246, 280, 86, 20);
		panel.add(txtRut);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Estable", "En observación", "Crítico"}));
		comboBox.setBounds(246, 218, 86, 20);
		panel.add(comboBox);
		
		JSpinner spinnerEdad_1_1 = new JSpinner();
		spinnerEdad_1_1.setModel(new SpinnerNumberModel(Integer.valueOf(0), null, null, Integer.valueOf(1)));
		spinnerEdad_1_1.setBounds(246, 186, 86, 20);
		panel.add(spinnerEdad_1_1);

	}
}
