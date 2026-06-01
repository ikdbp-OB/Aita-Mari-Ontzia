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

public class InsertarRuta extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldID;
	private JTextField textFieldNombre;
	private JTextField textField;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InsertarRuta frame = new InsertarRuta();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public InsertarRuta() {
		setTitle("Insertar datos (Ruta)");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 400, 360);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 1, 0, 0));

		JPanel panel = new JPanel();
		contentPane.add(panel);
		panel.setLayout(null);

		JPanel panelFooterBotones = new JPanel();
		panelFooterBotones.setBounds(0, 278, 374, 33);
		panel.add(panelFooterBotones);

		JButton btnVolver = new JButton("Volver");
		btnVolver.setBackground(UIManager.getColor("Button.background"));
		panelFooterBotones.add(btnVolver);

		JButton btnSalir = new JButton("Salir\r\n");
		btnSalir.setForeground(new Color(255, 255, 255));
		btnSalir.setBackground(new Color(220, 20, 60));
		panelFooterBotones.add(btnSalir);

		JSpinner spinnerEdad = new JSpinner();
		spinnerEdad.setModel(new SpinnerDateModel(new Date(1776981600000L), null, null, Calendar.DAY_OF_YEAR));
		spinnerEdad.setBounds(246, 140, 86, 20);
		panel.add(spinnerEdad);

		textFieldID = new JTextField();
		textFieldID.setBounds(246, 12, 86, 20);
		panel.add(textFieldID);
		textFieldID.setColumns(10);

		textFieldNombre = new JTextField();
		textFieldNombre.setColumns(10);
		textFieldNombre.setBounds(246, 53, 86, 20);
		panel.add(textFieldNombre);

		JLabel lblId = new JLabel("ID :");
		lblId.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblId.setBounds(47, 14, 46, 14);
		panel.add(lblId);

		JLabel lblNombre = new JLabel("Nombre :");
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNombre.setBounds(47, 54, 73, 17);
		panel.add(lblNombre);

		JLabel lblApellido = new JLabel("Fecha Inicio :");
		lblApellido.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblApellido.setBounds(47, 97, 86, 17);
		panel.add(lblApellido);

		JLabel lblEdad = new JLabel("Fecha Fin :");
		lblEdad.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblEdad.setBounds(47, 142, 73, 14);
		panel.add(lblEdad);

		JLabel Genero = new JLabel("ID Braco :");
		Genero.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Genero.setBounds(47, 185, 73, 14);
		panel.add(Genero);

		JButton btnInsertar = new JButton("Insertar");
		btnInsertar.setForeground(new Color(255, 255, 255));
		btnInsertar.setBackground(new Color(71, 190, 74));
		btnInsertar.setBounds(142, 231, 89, 23);
		panel.add(btnInsertar);

		JSeparator separator = new JSeparator();
		separator.setBounds(44, 275, 285, 2);
		panel.add(separator);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(246, 183, 86, 20);
		panel.add(textField);
		
		JSpinner spinnerEdad_1 = new JSpinner();
		spinnerEdad_1.setModel(new SpinnerDateModel(new Date(1769209200000L), null, null, Calendar.DAY_OF_YEAR));
		spinnerEdad_1.setBounds(246, 96, 86, 20);
		panel.add(spinnerEdad_1);

	}
	
}
