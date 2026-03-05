import org.mariuszgromada.math.mxparser.License;

public class Main {
    // Método main que ejecuta el programa
    public static void main(String[] args) {
        // Confirmo el uso no comercial de mXparser para eliminar las advertencias
        License.iConfirmNonCommercialUse("Proyecto académico - Método de Bisección");

        // Creo una ventana de tipo VentanaBase
        VentanaBase ventana = new VentanaBase();

        // Hago visible la ventana
        ventana.setVisible(true);
    }
}
