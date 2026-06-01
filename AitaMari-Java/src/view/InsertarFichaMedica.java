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

public class InsertarFichaMedica extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldID;
	private JTextField textField;
	private JTextField textField_1;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InsertarFichaMedica frame = new InsertarFichaMedica();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public InsertarFichaMedica() {
		setTitle("Insertar datos (Ficha Médica)");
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
		spinnerEdad.setModel(new SpinnerNumberModel(Integer.valueOf(100), Integer.valueOf(0), null, Integer.valueOf(1)));
		spinnerEdad.setBounds(246, 105, 86, 20);
		panel.add(spinnerEdad);

		textFieldID = new JTextField();
		textFieldID.setBounds(246, 12, 86, 20);
		panel.add(textFieldID);
		textFieldID.setColumns(10);

		JLabel lblId = new JLabel("ID :");
		lblId.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblId.setBounds(47, 14, 46, 14);
		panel.add(lblId);

		JLabel lblNombre = new JLabel("Talla (cm) :");
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNombre.setBounds(47, 46, 73, 17);
		panel.add(lblNombre);

		JLabel lblApellido = new JLabel("Peso (kg) :");
		lblApellido.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblApellido.setBounds(47, 75, 73, 17);
		panel.add(lblApellido);

		JLabel lblEdad = new JLabel("Constantes Vitales (mmHg) :");
		lblEdad.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblEdad.setBounds(47, 105, 171, 18);
		panel.add(lblEdad);

		JLabel Contacto = new JLabel("Temperatura Corporal (c º) :");
		Contacto.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Contacto.setBounds(47, 137, 171, 17);
		panel.add(Contacto);

		JLabel Genero = new JLabel("ID Rescatado :");
		Genero.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Genero.setBounds(47, 170, 86, 14);
		panel.add(Genero);

		JButton btnInsertar = new JButton("Insertar");
		btnInsertar.setForeground(new Color(255, 255, 255));
		btnInsertar.setBackground(new Color(71, 190, 74));
		btnInsertar.setBounds(142, 244, 89, 23);
		panel.add(btnInsertar);

		JSeparator separator = new JSeparator();
		separator.setBounds(44, 275, 285, 2);
		panel.add(separator);
		
		JLabel lblDniMdico = new JLabel("DNI Médico :");
		lblDniMdico.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblDniMdico.setBounds(47, 202, 73, 14);
		panel.add(lblDniMdico);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(246, 200, 86, 20);
		panel.add(textField);
		
		JSpinner spinnerEdad_1 = new JSpinner();
		spinnerEdad_1.setModel(new SpinnerNumberModel(Integer.valueOf(170), Integer.valueOf(0), null, Integer.valueOf(1)));
		spinnerEdad_1.setBounds(246, 43, 86, 20);
		panel.add(spinnerEdad_1);
		
		JSpinner spinnerPeso = new JSpinner();
		spinnerPeso.setModel(new SpinnerNumberModel(Float.valueOf(60), Float.valueOf(0), null, Float.valueOf(1)));
		spinnerPeso.setBounds(246, 74, 86, 20);
		panel.add(spinnerPeso);
		
		JSpinner spinnerTempCorp = new JSpinner();
		spinnerTempCorp.setModel(new SpinnerNumberModel(Float.valueOf(37), null, null, Float.valueOf(1)));
		spinnerTempCorp.setBounds(246, 136, 86, 20);
		panel.add(spinnerTempCorp);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(246, 168, 86, 20);
		panel.add(textField_1);

	}
}
