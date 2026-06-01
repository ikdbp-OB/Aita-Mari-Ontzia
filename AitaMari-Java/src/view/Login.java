package view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JLayeredPane;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import java.net.URL;

public class Login extends JFrame {
    private JTextField usuario;
    private JButton btnLogin;
    private JPasswordField contraseña;

    public JTextField getUsuario() { return usuario; }
    public JPasswordField getContraseña() { return contraseña; }
    public JButton getBtnLogin() { return btnLogin; }

    public Login() {
        setTitle("Aita Mari Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(getSize());
        setContentPane(layeredPane);

        JPanel contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(null);
        contentPanel.setBounds(0, 0, 400, 300);
        layeredPane.add(contentPanel, JLayeredPane.PALETTE_LAYER);

        btnLogin = new JButton("Log in");
        btnLogin.setFont(new Font("Tahoma", Font.BOLD, 11));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(new Color(0, 128, 192));
        btnLogin.setBounds(122, 203, 139, 30);
        contentPanel.add(btnLogin);

        contraseña = new JPasswordField();
        contraseña.setFont(new Font("Tahoma", Font.PLAIN, 11));
        contraseña.setBounds(161, 154, 100, 26);
        contentPanel.add(contraseña);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblPass.setBounds(82, 160, 85, 14);
        contentPanel.add(lblPass);

        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblUser.setBounds(106, 122, 69, 14);
        contentPanel.add(lblUser);

        usuario = new JTextField();
        usuario.setFont(new Font("Tahoma", Font.PLAIN, 11));
        usuario.setBounds(161, 117, 100, 26);
        contentPanel.add(usuario);

        JLabel lblBienv = new JLabel("Bienvenido");
        lblBienv.setFont(new Font("Pristina", Font.BOLD, 24));
        lblBienv.setBounds(21, 11, 100, 30);
        contentPanel.add(lblBienv);

        JLabel lblAitaMari = new JLabel("Aita Mari");
        lblAitaMari.setFont(new Font("Pristina", Font.BOLD, 24));
        lblAitaMari.setBounds(263, 11, 100, 30);
        contentPanel.add(lblAitaMari);
    }
}