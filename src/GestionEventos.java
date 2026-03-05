// Importo las clases necesarias
import java.awt.event.ActionEvent;       // Para detectar clicks en botones
import java.awt.event.ActionListener;    // Para escuchar eventos de los botones
import javax.swing.JOptionPane;          // Para mostrar mensajes de error
import javax.swing.JButton;              // Para identificar qué botón fue presionado

// Clase GestionEventos: se ejecuta cuando hago clic en un botón
// Implementa ActionListener para escuchar los eventos de los botones
public class GestionEventos implements ActionListener {
    
    // Guardo una referencia a la ventana para poder acceder a sus campos
    private VentanaBase ventana;
    
    // Constructor: recibe la ventana como parámetro
    public GestionEventos(VentanaBase ventana) {
        this.ventana = ventana;  // Guardo la ventana en el atributo
    }
    
    // Este método se ejecuta cuando hago clic en cualquier botón
    @Override
    public void actionPerformed(ActionEvent e) {
        // Obtengo cuál botón fue presionado
        JButton boton = (JButton) e.getSource();
        String textoBoton = boton.getText();
        
        // Si presionó "RESOLVER ECUACIÓN"
        if (textoBoton.equals("RESOLVER ECUACIÓN")) {
            try {
                // Intento obtener los valores ingresados
                // parseDouble convierte un String a double
                double a = Double.parseDouble(ventana.getValorA());
                double b = Double.parseDouble(ventana.getValorB());
                double tol = Double.parseDouble(ventana.getTolerancia());
                
                // Obtengo la ecuación ingresada
                String ecuacion = ventana.getEcuacion();
                
                // Valido que a sea menor que b
                if (a >= b) {
                    JOptionPane.showMessageDialog(
                        ventana,
                        "El valor de 'a' debe ser menor que 'b'",
                        "Error en el intervalo",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;  // Salgo del método sin continuar
                }
                
                // Valido que la tolerancia sea positiva
                if (tol <= 0) {
                    JOptionPane.showMessageDialog(
                        ventana,
                        "La tolerancia debe ser un número positivo",
                        "Error en la tolerancia",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;  // Salgo del método sin continuar
                }
                
                // Llamo al método de bisección con los parámetros
                String resultado = Algoritmos.resolverBiseccion(a, b, tol, ecuacion);
                
                // Muestro el resultado en el JTextArea
                ventana.mostrarResultado(resultado);
                
            } catch (NumberFormatException ex) {
                // Si hay un error al convertir a número, muestro un mensaje
                JOptionPane.showMessageDialog(
                    ventana,
                    "Error: Debes ingresar números válidos\n" +
                    "Ejemplo: a=1.0, b=3.0, tolerancia=0.01",
                    "Error de entrada",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
        // Si presionó "LIMPIAR"
        else if (textoBoton.equals("LIMPIAR")) {
            // Limpio todos los campos y el resultado
            ventana.limpiarCampos();
        }
    }
}
