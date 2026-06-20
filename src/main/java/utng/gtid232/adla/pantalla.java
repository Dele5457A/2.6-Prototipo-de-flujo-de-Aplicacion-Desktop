package utng.gtid232.adla;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import java.io.IOException;
import javafx.scene.input.MouseEvent;

public class pantalla {

    @FXML 
    private TextField txtDisponibles;
    @FXML 
    private TextField txtPrestados;
    @FXML
    private TextField txtMantenimiento;
    @FXML 
    private TextField Busqueda_avanzada;
    @FXML 
    private ToggleButton toggleAviso;
    @FXML 
    private Slider slider;
    @FXML 
    private CheckBox checkColumna;
    @FXML 
    private TextField txtNombreP;
    @FXML 
    private TextField txtTipoM;
    @FXML 
    private DatePicker txtDiaE;
    @FXML 
    private Button btnGuardar;
    @FXML 
    private Button btnVolverdos;
    @FXML 
    private Button btnverhistorial1;
    @FXML 
    private TextField txtNombreE;
    @FXML 
    private ChoiceBox<String> cbOpciones;
    @FXML 
    private Button btnVolver;
    @FXML 
    private TextField txtSolicitante;
    @FXML 
    private TextField txtMaterial;
    @FXML 
    private DatePicker txtFechaPrestamo;
    @FXML 
    private Button btnAgregar;
    @FXML 
    private Button btnVolveruno;
    @FXML 
    private DatePicker dpFechaInicio;
    @FXML 
    private DatePicker dpFechaFin;
    @FXML 
    private MenuButton cboTipoMaterial;
    @FXML 
    private MenuButton cboTipodeReportes;
    @FXML 
    private MenuButton cboTipodeEstado;   
    @FXML 
    private Label lblInventario;
    @FXML 
    private TableView<?> tblInventario; 
    @FXML 
    private Pane tablaPrestamos;
    @FXML 
    private MenuButton colAcciones;
    @FXML 
    private TextField txtCodigo;
    @FXML 
    private TextField txtNombre;
    @FXML 
    private ComboBox<String> cbCategoria;
    @FXML 
    private Label lblResultado;
    @FXML 
    private TextField txtCodigoPrestamo;
    @FXML 
    private TextField txtAlumno;
    @FXML 
    private TextField txtFecha;
    @FXML
    private Label lblResultadoPrestamo;

    // --- MÉTODOS DE NAVEGACIÓN ---

    @FXML
    void volverMenu(ActionEvent event) {
        try {
            App.setRoot("pantalla_inicio"); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleInicio(ActionEvent event) {
        try { 
            App.setRoot("pantalla_inicio"); 
        } catch (IOException e) { 
            e.printStackTrace(); 
        }
    }

    @FXML
    void regresarInventario(ActionEvent event) {
        try {
            App.setRoot("Inventario"); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleInventario(ActionEvent event) {
        try { 
            App.setRoot("Inventario"); 
        } catch (IOException e) { 
            e.printStackTrace(); 
        }
    }

    @FXML
    void irInventario(ActionEvent event) {
        try {
            App.setRoot("Inventario");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleConfiguracion(ActionEvent event) {
        try {
            App.setRoot("form_configuracion"); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void abrirConfiguracion(ActionEvent event) {
        try {
            App.setRoot("form_configuracion");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleRegresar(ActionEvent event) {
        try {
            App.setRoot("pantalla_inicio"); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void abrirHistorial(ActionEvent event) {
        try {
            App.setRoot("pantalla_historial");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleHistorial(ActionEvent event) {
        try { 
            App.setRoot("pantalla_historial"); 
        } catch (IOException e) { 
            e.printStackTrace(); 
        }
    }

    @FXML
    void verHistorial(ActionEvent event) {
        try { 
            App.setRoot("pantalla_historial"); 
        } catch (IOException e) { 
            e.printStackTrace(); 
        }
    }

    @FXML
    void abrirReporte(ActionEvent event) {
        try {
            App.setRoot("form_reportes");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void irDevolucion(ActionEvent event) {
        try {
            App.setRoot("form_Devolucion");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void irEstadoMaterial(ActionEvent event) {
        try {
            App.setRoot("form_Estado");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handlePrestamos(ActionEvent event) {
        try { 
            App.setRoot("form_Prestamo"); 
        } catch (IOException e) { 
            e.printStackTrace(); 
        }
    }


    @FXML
    void handleMostrarResumen(ActionEvent event) {
        if (txtDisponibles != null) txtDisponibles.setVisible(true);
        if (txtPrestados != null) txtPrestados.setVisible(true);
        if (txtMantenimiento != null) txtMantenimiento.setVisible(true);
    }

    @FXML
    void guardarConfiguracion(ActionEvent event) {
    }

    @FXML
    void registrarDevolucion(ActionEvent event) {
    }

    @FXML
    void registrarEstadoMaterial(ActionEvent event) {
    }

    @FXML
    void registrarPrestamo(ActionEvent event) {
    }

    @FXML
    void buscarPrestamo(ActionEvent event) {
    }
    @FXML
    void registrarObjeto(ActionEvent event) {
    }

    @FXML
    void registrar(ActionEvent event) {

    }
    @FXML
    void iniciarSesion(ActionEvent event) {
    try {
        App.setRoot("pantalla_inicio");
    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    void crearCuenta(ActionEvent event) {
    try {
        App.setRoot("Registroin");
    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    void recuperarContrasena(MouseEvent event) {
    try {
        App.setRoot("Contraseña");
    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    void volverLogin(ActionEvent event) {
    try {
        App.setRoot("login");
    } catch (IOException e) {
        e.printStackTrace();
    }
    }
}