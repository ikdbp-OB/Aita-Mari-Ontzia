package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import repositorios.RepoUsuario;
import view.Login;
import view.VistaInicio;

public class ControllerLogin {
    private Login log;

    public ControllerLogin(Login loginView) {
        this.log = loginView;
        this.log.getBtnLogin().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verificarUsuario();
            }
        });
    }

    private void verificarUsuario() {
        String user = log.getUsuario().getText();
        String pass = new String(log.getContraseña().getPassword());
        
        if (RepoUsuario.verificarUsuario(user, pass)) {
            log.dispose();
            VistaInicio vInicio = new VistaInicio();
            ControllerInicio cInicio = new ControllerInicio(vInicio);
            cInicio.iniciar();
        } else {
            JOptionPane.showMessageDialog(log, "Usuario o contraseña incorrectos");
        }
    }

    public void iniciar() {
        log.setLocationRelativeTo(null);
        log.setVisible(true);
    }
}