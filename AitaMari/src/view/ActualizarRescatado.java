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

public class ActualizarRescatado extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtBusquedaID;
	private JTextField txtPasaporte;
	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtFecNac;
	private JTextField txtGenero;
	private JTextField txtPais;
	private JTextField txtIdRescate;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ActualizarRescatado frame = new ActualizarRescatado();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ActualizarRescatado() {
		setTitle("Actualizar Rescatado");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 400, 420); 
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelPrincipal = new JPanel();
		contentPane.add(panelPrincipal, BorderLayout.CENTER);
		panelPrincipal.setLayout(null);

		JLabel lblBusqueda = new JLabel("ID Rescatado:");
		lblBusqueda.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblBusqueda.setBounds(27, 14, 100, 20);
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

		JLabel lblPas = new JLabel("Pasaporte:");
		lblPas.setBounds(40, 70, 100, 20);
		panelPrincipal.add(lblPas);

		txtPasaporte = new JTextField();
		txtPasaporte.setBounds(150, 70, 180, 20);
		panelPrincipal.add(txtPasaporte);

		JLabel lblNom = new JLabel("Nombre:");
		lblNom.setBounds(40, 100, 100, 20);
		panelPrincipal.add(lblNom);

		txtNombre = new JTextField();
		txtNombre.setBounds(150, 100, 180, 20);
		panelPrincipal.add(txtNombre);

		JLabel lblApe = new JLabel("Apellidos:");
		lblApe.setBounds(40, 130, 100, 20);
		panelPrincipal.add(lblApe);

		txtApellidos = new JTextField();
		txtApellidos.setBounds(150, 130, 180, 20);
		panelPrincipal.add(txtApellidos);

		JLabel lblFec = new JLabel("Fec. Nac (YYYY-MM-DD):");
		lblFec.setFont(new Font("Tahoma", Font.PLAIN, 10)); // Smaller font to fit date hint
		lblFec.setBounds(20, 160, 125, 20);
		panelPrincipal.add(lblFec);

		txtFecNac = new JTextField();
		txtFecNac.setBounds(150, 160, 180, 20);
		panelPrincipal.add(txtFecNac);

		JLabel lblGen = new JLabel("Género:");
		lblGen.setBounds(40, 190, 100, 20);
		panelPrincipal.add(lblGen);

		txtGenero = new JTextField();
		txtGenero.setBounds(150, 190, 180, 20);
		panelPrincipal.add(txtGenero);

		JLabel lblPai = new JLabel("País:");
		lblPai.setBounds(40, 220, 100, 20);
		panelPrincipal.add(lblPai);

		txtPais = new JTextField();
		txtPais.setBounds(150, 220, 180, 20);
		panelPrincipal.add(txtPais);

		JButton btnActualizar = new JButton("Actualizar Rescatado");
		btnActualizar.setForeground(Color.WHITE);
		btnActualizar.setBackground(new Color(71, 190, 74));
		btnActualizar.setBounds(110, 260, 160, 30);
		panelPrincipal.add(btnActualizar);
		
		JSeparator separatorBottom = new JSeparator();
		separatorBottom.setBounds(61, 310, 260, 2);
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