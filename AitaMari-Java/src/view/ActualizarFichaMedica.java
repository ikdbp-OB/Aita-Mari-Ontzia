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

public class ActualizarFichaMedica extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtBusquedaID;
	private JTextField txtIdRescatado;
	private JTextField txtDniMedico;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ActualizarFichaMedica frame = new ActualizarFichaMedica();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ActualizarFichaMedica() {
		setTitle("Actualizar Ficha Médica");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 400, 420);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelPrincipal = new JPanel();
		contentPane.add(panelPrincipal, BorderLayout.CENTER);
		panelPrincipal.setLayout(null);

		JLabel lblBusqueda = new JLabel("ID Ficha:");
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

		JLabel lbl1 = new JLabel("Talla (cm):");
		lbl1.setBounds(40, 70, 100, 20);
		panelPrincipal.add(lbl1);

		JLabel lbl2 = new JLabel("Peso (kg):");
		lbl2.setBounds(40, 100, 100, 20);
		panelPrincipal.add(lbl2);

		JLabel lbl3 = new JLabel("Const Vitales:");
		lbl3.setBounds(40, 130, 100, 20);
		panelPrincipal.add(lbl3);

		JLabel lbl4 = new JLabel("Temperatura Corp:");
		lbl4.setBounds(40, 160, 100, 20);
		panelPrincipal.add(lbl4);

		JLabel lbl5 = new JLabel("ID Rescatado:");
		lbl5.setBounds(40, 190, 100, 20);
		panelPrincipal.add(lbl5);

		txtIdRescatado = new JTextField();
		txtIdRescatado.setBounds(150, 190, 180, 20);
		panelPrincipal.add(txtIdRescatado);

		JLabel lbl6 = new JLabel("DNI Médico:");
		lbl6.setBounds(40, 220, 100, 20);
		panelPrincipal.add(lbl6);

		txtDniMedico = new JTextField();
		txtDniMedico.setBounds(150, 220, 180, 20);
		panelPrincipal.add(txtDniMedico);

		JButton btnActualizar = new JButton("Actualizar Ficha");
		btnActualizar.setForeground(Color.WHITE);
		btnActualizar.setBackground(new Color(71, 190, 74));
		btnActualizar.setBounds(110, 270, 160, 30);
		panelPrincipal.add(btnActualizar);
		
		JSeparator separatorBottom = new JSeparator();
		separatorBottom.setBounds(61, 320, 260, 2);
		panelPrincipal.add(separatorBottom);
		
		JSpinner spinnerTempCorp = new JSpinner();
		spinnerTempCorp.setModel(new SpinnerNumberModel(Float.valueOf(37), null, null, Float.valueOf(1)));
		spinnerTempCorp.setBounds(150, 161, 180, 20);
		panelPrincipal.add(spinnerTempCorp);
		
		JSpinner spinnerEdad = new JSpinner();
		spinnerEdad.setModel(new SpinnerNumberModel(Integer.valueOf(100), Integer.valueOf(0), null, Integer.valueOf(1)));
		spinnerEdad.setBounds(150, 131, 180, 19);
		panelPrincipal.add(spinnerEdad);
		
		JSpinner spinnerPeso = new JSpinner();
		spinnerPeso.setModel(new SpinnerNumberModel(Float.valueOf(60), Float.valueOf(0), null, Float.valueOf(1)));
		spinnerPeso.setBounds(150, 101, 180, 20);
		panelPrincipal.add(spinnerPeso);
		
		JSpinner spinnerEdad_1 = new JSpinner();
		spinnerEdad_1.setModel(new SpinnerNumberModel(Integer.valueOf(170), Integer.valueOf(0), null, Integer.valueOf(1)));
		spinnerEdad_1.setBounds(150, 70, 180, 20);
		panelPrincipal.add(spinnerEdad_1);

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