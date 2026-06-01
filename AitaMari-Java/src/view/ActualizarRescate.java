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
import javax.swing.SpinnerNumberModel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.SpinnerDateModel;
import java.util.Date;
import java.util.Calendar;

public class ActualizarRescate extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtBusquedaID;
	private JTextField txtUbicacion;
	private JTextField txtMedios;
	private JTextField txtResponsable;
	private JTextField txtIdRuta;
	private JSpinner spinNumRescatados;
	private JComboBox<String> comboEstado;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ActualizarRescate frame = new ActualizarRescate();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ActualizarRescate() {
		setTitle("Actualizar Rescate");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 400, 450); 
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelPrincipal = new JPanel();
		contentPane.add(panelPrincipal, BorderLayout.CENTER);
		panelPrincipal.setLayout(null);

		JLabel lblBusqueda = new JLabel("ID Rescate:");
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

		txtUbicacion = new JTextField();
		txtUbicacion.setBounds(150, 100, 180, 20);
		panelPrincipal.add(txtUbicacion);

		JLabel lblMed = new JLabel("Medios:");
		lblMed.setBounds(37, 130, 100, 20);
		panelPrincipal.add(lblMed);

		txtMedios = new JTextField();
		txtMedios.setBounds(150, 130, 180, 20);
		panelPrincipal.add(txtMedios);

		txtResponsable = new JTextField();
		txtResponsable.setBounds(150, 160, 180, 20);
		panelPrincipal.add(txtResponsable);

		JLabel lblNum = new JLabel("Num. Rescatados:");
		lblNum.setBounds(37, 191, 120, 20);
		panelPrincipal.add(lblNum);

		spinNumRescatados = new JSpinner();
		spinNumRescatados.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
		spinNumRescatados.setBounds(150, 190, 180, 20);
		panelPrincipal.add(spinNumRescatados);

		JLabel lblEst = new JLabel("Estado:");
		lblEst.setBounds(37, 220, 100, 20);
		panelPrincipal.add(lblEst);

		comboEstado = new JComboBox<String>();
		comboEstado.setModel(new DefaultComboBoxModel(new String[] {"Estable", "En observación", "Crítico"}));
		comboEstado.setBounds(150, 220, 180, 20);
		panelPrincipal.add(comboEstado);

		JLabel lblRut = new JLabel("ID Ruta:");
		lblRut.setBounds(37, 250, 100, 20);
		panelPrincipal.add(lblRut);

		txtIdRuta = new JTextField();
		txtIdRuta.setBounds(150, 250, 180, 20);
		panelPrincipal.add(txtIdRuta);

		JButton btnActualizar = new JButton("Actualizar Rescate");
		btnActualizar.setForeground(Color.WHITE);
		btnActualizar.setBackground(new Color(71, 190, 74));
		btnActualizar.setBounds(110, 290, 160, 30);
		panelPrincipal.add(btnActualizar);
		
		JSeparator separatorBottom = new JSeparator();
		separatorBottom.setBounds(61, 340, 260, 2);
		panelPrincipal.add(separatorBottom);
		
		JLabel lblFechaYHora = new JLabel("Fecha y Hora:");
		lblFechaYHora.setBounds(37, 73, 100, 20);
		panelPrincipal.add(lblFechaYHora);
		
		JLabel lblUbicacin = new JLabel("Ubicación:");
		lblUbicacin.setBounds(37, 103, 100, 20);
		panelPrincipal.add(lblUbicacin);
		
		JLabel lblResponsableidvol = new JLabel("Responsable (IDVol):");
		lblResponsableidvol.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblResponsableidvol.setBounds(37, 160, 120, 20);
		panelPrincipal.add(lblResponsableidvol);
		
		JSpinner spinNumRescatados_1 = new JSpinner();
		spinNumRescatados_1.setModel(new SpinnerDateModel(new Date(1777240800000L), null, null, Calendar.DAY_OF_YEAR));
		spinNumRescatados_1.setBounds(150, 70, 180, 20);
		panelPrincipal.add(spinNumRescatados_1);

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