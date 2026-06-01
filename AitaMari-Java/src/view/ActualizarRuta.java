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

public class ActualizarRuta extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtBusquedaID;
	private JTextField txtNombre;
	private JTextField txtFechaIni;
	private JTextField txtFechaFin;
	private JTextField txtIdBarco;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ActualizarRuta frame = new ActualizarRuta();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ActualizarRuta() {
		setTitle("Actualizar Ruta");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 400, 383);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelPrincipal = new JPanel();
		contentPane.add(panelPrincipal, BorderLayout.CENTER);
		panelPrincipal.setLayout(null);

		JLabel lblBusqueda = new JLabel("ID Ruta:");
		lblBusqueda.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblBusqueda.setBounds(47, 14, 70, 20);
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

		JLabel lblIni = new JLabel("Fecha Inicio:");
		lblIni.setBounds(40, 100, 100, 20);
		panelPrincipal.add(lblIni);

		txtFechaIni = new JTextField();
		txtFechaIni.setBounds(150, 100, 180, 20);
		panelPrincipal.add(txtFechaIni);

		JLabel lblFin = new JLabel("Fecha Fin:");
		lblFin.setBounds(40, 130, 100, 20);
		panelPrincipal.add(lblFin);

		txtFechaFin = new JTextField();
		txtFechaFin.setBounds(150, 130, 180, 20);
		panelPrincipal.add(txtFechaFin);

		JLabel lblBar = new JLabel("ID Barco:");
		lblBar.setBounds(40, 160, 100, 20);
		panelPrincipal.add(lblBar);

		txtIdBarco = new JTextField();
		txtIdBarco.setBounds(150, 160, 180, 20);
		panelPrincipal.add(txtIdBarco);

		JButton btnActualizar = new JButton("Actualizar Ruta");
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