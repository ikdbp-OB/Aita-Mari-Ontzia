package view;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JSeparator;
import javax.swing.UIManager;
import javax.swing.JComboBox;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.DefaultComboBoxModel;

public class ActualizarMedico extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtBusquedaID;
	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtContacto;
	private JSpinner spinEdad;
	private JComboBox<String> comboGenero;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ActualizarMedico frame = new ActualizarMedico();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ActualizarMedico() {
		setTitle("Actualizar Médico");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 400, 383);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelPrincipal = new JPanel();
		contentPane.add(panelPrincipal, BorderLayout.CENTER);
		panelPrincipal.setLayout(null);

		JLabel lblBusqueda = new JLabel("DNI Médico:");
		lblBusqueda.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblBusqueda.setBounds(37, 14, 90, 20);
		panelPrincipal.add(lblBusqueda);

		txtBusquedaID = new JTextField();
		txtBusquedaID.setBounds(127, 15, 120, 20);
		panelPrincipal.add(txtBusquedaID);

		JButton btnBuscar = new JButton("✔");
		btnBuscar.setForeground(Color.WHITE);
		btnBuscar.setBackground(new Color(71, 190, 74));
		btnBuscar.setBounds(257, 15, 50, 20);
		panelPrincipal.add(btnBuscar);

		JSeparator separatorTop = new JSeparator();
		separatorTop.setBounds(20, 50, 340, 2);
		panelPrincipal.add(separatorTop);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(40, 70, 100, 20);
		panelPrincipal.add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(150, 70, 180, 20);
		panelPrincipal.add(txtNombre);

		JLabel lblApe = new JLabel("Apellidos:");
		lblApe.setBounds(40, 100, 100, 20);
		panelPrincipal.add(lblApe);

		txtApellidos = new JTextField();
		txtApellidos.setBounds(150, 100, 180, 20);
		panelPrincipal.add(txtApellidos);

		JLabel lblEdad = new JLabel("Edad:");
		lblEdad.setBounds(40, 130, 100, 20);
		panelPrincipal.add(lblEdad);

		spinEdad = new JSpinner();
		spinEdad.setModel(new SpinnerNumberModel(25, 18, 100, 1));
		spinEdad.setBounds(150, 130, 60, 20);
		panelPrincipal.add(spinEdad);

		JLabel lblCon = new JLabel("Contacto:");
		lblCon.setBounds(40, 160, 100, 20);
		panelPrincipal.add(lblCon);

		txtContacto = new JTextField();
		txtContacto.setBounds(150, 160, 180, 20);
		panelPrincipal.add(txtContacto);

		JLabel lblGen = new JLabel("Género:");
		lblGen.setBounds(40, 190, 100, 20);
		panelPrincipal.add(lblGen);

		comboGenero = new JComboBox<String>();
		comboGenero.setModel(new DefaultComboBoxModel<String>(new String[] {"Masculino", "Femenino"}));
		comboGenero.setBounds(150, 190, 120, 20);
		panelPrincipal.add(comboGenero);

		JButton btnActualizar = new JButton("Actualizar Médico");
		btnActualizar.setForeground(Color.WHITE);
		btnActualizar.setBackground(new Color(71, 190, 74));
		btnActualizar.setBounds(110, 234, 160, 30);
		panelPrincipal.add(btnActualizar);
		
		JSeparator separatorBottom = new JSeparator();
		separatorBottom.setBounds(61, 288, 260, 2);
		panelPrincipal.add(separatorBottom);

		JPanel panelBotonesInferiores = new JPanel();
		contentPane.add(panelBotonesInferiores, BorderLayout.SOUTH);

		JButton btnVolver = new JButton("Volver");
		panelBotonesInferiores.add(btnVolver);

		JButton btnSalir = new JButton("Salir");
		btnSalir.setForeground(Color.WHITE);
		btnSalir.setBackground(new Color(220, 20, 60));
		panelBotonesInferiores.add(btnSalir);
	}
}