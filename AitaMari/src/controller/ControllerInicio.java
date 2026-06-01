package controller;

import view.VistaInicio;
import view.VistaGestion;

public class ControllerInicio {
    private VistaInicio vista;

    public ControllerInicio(VistaInicio vista) {
        this.vista = vista;

        // Tabla: Voluntario
        this.vista.getBtnVoluntarios().addActionListener(e -> 
            abrir("Voluntario", new String[]{"IDVol", "Nombre", "Apellido", "Edad", "Contacto", "Género"}));

        // Tabla: Barco
        this.vista.getBtnBarcos().addActionListener(e -> 
            abrir("Barco", new String[]{"IDBarco", "Nombre", "Capitán", "MaxTrip", "Modelo"}));

        // Tabla: Ruta
        this.vista.getBtnRutas().addActionListener(e -> 
            abrir("Ruta", new String[]{"IDRuta", "Nombre", "FechaInicio", "FechaFin", "IDBarco"}));

        // Tabla: Rescate
        this.vista.getBtnRescates().addActionListener(e -> 
            abrir("Rescate", new String[]{"IDRescate", "FechaHora", "Ubicación", "Medios", "Responsable", "NumRescatado", "EstadoRescatado", "IDRuta"}));

        // Tabla: Rescatado
        this.vista.getBtnRescatados().addActionListener(e -> 
            abrir("Rescatado", new String[]{"IDRescatado", "NumPasaporte", "Nombre", "Apellidos", "FecNac", "Género", "Pais", "IDRescate"}));

        // Tabla: Médico
        this.vista.getBtnMedicos().addActionListener(e -> 
            abrir("Médico", new String[]{"DNIMédico", "Nombre", "Apellidos", "Edad", "Contacto", "Género"}));

        // Tabla: FichaMédica
        this.vista.getBtnFichaMedica().addActionListener(e -> 
            abrir("FichaMédica", new String[]{"IDFicha", "Talla", "Peso", "ConstVit", "TempCorp", "IDRescatado", "DNIMédico"}));

        // Tabla: Tratamiento
        this.vista.getBtnTratamientos().addActionListener(e -> 
            abrir("Tratamiento", new String[]{"IDTratamiento", "Nombre", "FechaHora", "Notas", "IDFicha"}));

        // Botón Salir
        this.vista.getBtnSalir().addActionListener(e -> System.exit(0));
    }

    private void abrir(String tabla, String[] cols) {
        VistaGestion vg = new VistaGestion("Gestión de " + tabla, cols);
        ControllerGestion cg = new ControllerGestion(vg, tabla);
        cg.iniciar();
    }

    public void iniciar() {
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
}