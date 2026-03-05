import javax.swing.*;
import java.awt.*;

public class VentanaBase extends JFrame {

    // JLabel
    private JLabel lblA;
    private JLabel lblB;
    private JLabel lblTol;
    private JLabel lblEcuacion;

    // JTextField
    private JTextField txtA; // Para ingresar el valor A
    private JTextField txtB; // Para ingresar el valor B
    private JTextField txtTol; // Para ingresar la tolerancia
    private JTextField txtEcuacion; // Para ingresar la ecuación

    // Botones
    private JButton btnResolver;
    private JButton btnLimpiar;

    // JTextArea
    private JTextArea txtResultado;

    public VentanaBase() {
        // Configuraciones básicas de la ventana
        setTitle("Método de Bisección - Ecuaciones");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 600);
        setLocationRelativeTo(null);
        setResizable(false); // no se pueda redimensionar

        setLayout(null);

        // campo para ingresar el valor de a, b, tolerancia y ecuación
        // etiqueta para a
        lblA = new JLabel("Valor de a (mínimo del intervalo):");
        lblA.setBounds(20, 20, 300, 30);
        add(lblA);
        // campo para a
        txtA = new JTextField();
        txtA.setBounds(20, 50, 350, 30);
        txtA.setText("1.0"); // Valor por defecto
        add(txtA);

        // etiqueta para b
        lblB = new JLabel("Valor de b (máximo del intervalo):");
        lblB.setBounds(20, 90, 300, 30);
        add(lblB);
        // campo para b
        txtB = new JTextField();
        txtB.setBounds(20, 120, 350, 30);
        txtB.setText("3.0"); // Valor por defecto
        add(txtB);

        // etiqueta para tolerancia
        lblTol = new JLabel("Tolerancia (qué tan preciso debe ser el resultado):");
        lblTol.setBounds(20, 160, 400, 30);
        add(lblTol);

        txtTol = new JTextField();
        txtTol.setBounds(20, 190, 350, 30);
        txtTol.setText("0.001"); // Valor por defecto
        add(txtTol);

        // etiqueta para ecuación
        lblEcuacion = new JLabel("Ingrese la ecuación f(x) (Ejemplo: x^2 - 2, cos(x)-x, etc):");
        lblEcuacion.setBounds(20, 230, 500, 30);
        add(lblEcuacion);

        // campo para ecuación
        txtEcuacion = new JTextField();
        txtEcuacion.setBounds(20, 260, 350, 30);
        txtEcuacion.setText("x^2 - 2"); // Ecuación por defecto
        add(txtEcuacion);

        // Botones
        btnResolver = new JButton("RESOLVER ECUACIÓN");
        btnResolver.setBounds(20, 310, 170, 40);
        // ActionListener que ejecuta código cuando hago clic
        btnResolver.addActionListener(new GestionEventos(this));
        add(btnResolver);

        // Botón para limpiar campos
        btnLimpiar = new JButton("LIMPIAR");
        btnLimpiar.setBounds(200, 310, 170, 40);
        btnLimpiar.addActionListener(new GestionEventos(this));
        add(btnLimpiar);

        // Etiqueta para resultados
        JLabel lblRes = new JLabel("Resultados:");
        lblRes.setBounds(20, 360, 300, 30);
        add(lblRes);

        // JTextArea
        txtResultado = new JTextArea();
        txtResultado.setEditable(false); // (solo lectura)
        txtResultado.setFont(new Font("Courier New", Font.PLAIN, 11)); // Fuente monoespaciada
        txtResultado.setBounds(20, 360, 860, 200);
        add(txtResultado);
    }

    // Método para obtener el valor que ingresó en txtA
    public String getValorA() {
        return txtA.getText();
    }

    // Método para obtener el valor que ingresó en txtB
    public String getValorB() {
        return txtB.getText();
    }

    // Método para obtener la tolerancia
    public String getTolerancia() {
        return txtTol.getText();
    }

    // Método para obtener la ecuación
    public String getEcuacion() {
        return txtEcuacion.getText();
    }

    // Método para mostrar el resultado en el JTextArea
    public void mostrarResultado(String resultado) {
        txtResultado.setText(resultado);
    }

    // Método para limpiar todos los campos
    public void limpiarCampos() {
        txtA.setText("");
        txtB.setText("");
        txtTol.setText("");
        txtEcuacion.setText("");
        txtResultado.setText("");
    }
}
