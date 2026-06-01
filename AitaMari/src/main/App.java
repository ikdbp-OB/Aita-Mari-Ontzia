package main;

import controller.ControllerLogin;
import view.Login;
import repositorios.ConectorBD;

public class App {
    public static void main(String[] args) {
        // 1. Initialize the Database Connection first
        ConectorBD.conectar();

        // 2. Create the View
        Login vista = new Login();

        // 3. Create the Controller and pass the view to it
        ControllerLogin control = new ControllerLogin(vista);

        // 4. Show the window
        control.iniciar();
    }
}