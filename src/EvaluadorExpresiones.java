import org.mariuszgromada.math.mxparser.*;

public class EvaluadorExpresiones {

    private Expression expresion;
    private Argument x;

    // Constructor que recibe la expresión matemática.
    public EvaluadorExpresiones(String expresionTexto) {
        x = new Argument("x = 0");
        expresion = new Expression(normalizar(expresionTexto), x);
    }

    // Evalúa la función en un valor específico de x.
    public double evaluar(double valorX) throws Exception {

        x.setArgumentValue(valorX);

        if (!expresion.checkSyntax()) {
            throw new Exception("Error de sintaxis: " + expresion.getErrorMessage());
        }

        double resultado = expresion.calculate();

        if (Double.isNaN(resultado) || Double.isInfinite(resultado)) {
            throw new Exception("Resultado inválido (NaN o infinito).");
        }

        return resultado;
    }

    // Normaliza algunas expresiones comunes.
    private String normalizar(String expr) {
        expr = expr.trim().toLowerCase();
        // Reemplazar e^x por exp(x)
        expr = expr.replaceAll("e\\^x", "exp(x)");

        return expr;
    }

    public String getExpresion() {
        return expresion.getExpressionString();
    }
}