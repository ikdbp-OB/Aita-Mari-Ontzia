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
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import java.util.Date;
import java.util.Calendar;

public class ActualizarTratamiento extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtBusquedaID;
	private JTextField txtNombre;
	private JTextField txtNotas;
	private JTextField txtIdFicha;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ActualizarTratamiento frame = new ActualizarTratamiento();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ActualizarTratamiento() {
		setTitle("Actualizar Tratamiento");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 400, 383);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelPrincipal = new JPanel();
		contentPane.add(panelPrincipal, BorderLayout.CENTER);
		panelPrincipal.setLayout(null);

		JLabel lblBusqueda = new JLabel("ID Trat:");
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

		JLabel lblFec = new JLabel("Fecha y Hora:");
		lblFec.setBounds(40, 100, 100, 20);
		panelPrincipal.add(lblFec);

		JLabel lblNot = new JLabel("Notas:");
		lblNot.setBounds(40, 130, 100, 20);
		panelPrincipal.add(lblNot);

		txtNotas = new JTextField();
		txtNotas.setBounds(150, 130, 180, 20);
		panelPrincipal.add(txtNotas);

		JLabel lblFic = new JLabel("ID Ficha Médica:");
		lblFic.setBounds(40, 160, 100, 20);
		panelPrincipal.add(lblFic);

		txtIdFicha = new JTextField();
		txtIdFicha.setBounds(150, 160, 180, 20);
		panelPrincipal.add(txtIdFicha);

		JButton btnActualizar = new JButton("Actualizar Tratamiento");
		btnActualizar.setForeground(Color.WHITE);
		btnActualizar.setBackground(new Color(71, 190, 74));
		btnActualizar.setBounds(100, 234, 180, 30);
		panelPrincipal.add(btnActualizar);
		
		JSeparator separatorBottom = new JSeparator();
		separatorBottom.setBounds(61, 288, 260, 2);
		panelPrincipal.add(separatorBottom);
		
		JSpinner spinnerTempCorp = new JSpinner();
		spinnerTempCorp.setModel(new SpinnerDateModel(new Date(1777240800000L), null, null, Calendar.DAY_OF_YEAR));
		spinnerTempCorp.setBounds(150, 101, 180, 19);
		panelPrincipal.add(spinnerTempCorp);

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