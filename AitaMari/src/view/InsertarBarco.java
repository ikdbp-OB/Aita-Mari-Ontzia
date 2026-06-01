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

public class InsertarBarco extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldID;
	private JTextField textFieldNombre;
	private JTextField textFieldApellido;
	private JTextField textField_4;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InsertarBarco frame = new InsertarBarco();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public InsertarBarco() {
		setTitle("Insertar datos (Barco)");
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
		spinnerEdad.setModel(new SpinnerNumberModel(20, 18, 100, 1));
		spinnerEdad.setBounds(246, 128, 86, 20);
		panel.add(spinnerEdad);

		textFieldID = new JTextField();
		textFieldID.setBounds(246, 12, 86, 20);
		panel.add(textFieldID);
		textFieldID.setColumns(10);

		textFieldNombre = new JTextField();
		textFieldNombre.setColumns(10);
		textFieldNombre.setBounds(246, 53, 86, 20);
		panel.add(textFieldNombre);

		textFieldApellido = new JTextField();
		textFieldApellido.setColumns(10);
		textFieldApellido.setBounds(246, 91, 86, 20);
		panel.add(textFieldApellido);

		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(246, 167, 86, 20);
		panel.add(textField_4);

		JLabel lblId = new JLabel("ID :");
		lblId.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblId.setBounds(47, 14, 46, 14);
		panel.add(lblId);

		JLabel lblNombre = new JLabel("Nombre :");
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNombre.setBounds(47, 54, 73, 17);
		panel.add(lblNombre);

		JLabel lblApellido = new JLabel("Capitán :");
		lblApellido.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblApellido.setBounds(47, 92, 73, 17);
		panel.add(lblApellido);

		JLabel lblEdad = new JLabel("MaxTrip:");
		lblEdad.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblEdad.setBounds(47, 130, 62, 14);
		panel.add(lblEdad);

		JLabel Contacto = new JLabel("Modelo :");
		Contacto.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Contacto.setBounds(47, 168, 73, 17);
		panel.add(Contacto);

		JButton btnInsertar = new JButton("Insertar");
		btnInsertar.setForeground(new Color(255, 255, 255));
		btnInsertar.setBackground(new Color(71, 190, 74));
		btnInsertar.setBounds(142, 231, 89, 23);
		panel.add(btnInsertar);

		JSeparator separator = new JSeparator();
		separator.setBounds(44, 275, 285, 2);
		panel.add(separator);

	}
	
}
