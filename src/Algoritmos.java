public class Algoritmos {

    // Método que resuelve la ecuación
    public static String resolverBiseccion(double a, double b, double tol, String ecuacion) {
        StringBuilder resultado = new StringBuilder();

        try {
            // Creo evaluadores para calcular f(a), f(b), f(m)
            EvaluadorExpresiones evalA = new EvaluadorExpresiones(ecuacion);
            EvaluadorExpresiones evalB = new EvaluadorExpresiones(ecuacion);
            EvaluadorExpresiones evalM = new EvaluadorExpresiones(ecuacion);

            // Calculo f(a) y f(b)
            double fa = evalA.evaluar(a);
            double fb = evalB.evaluar(b);

            // Verifico si la evaluación fue correcta
            if (Double.isNaN(fa) || Double.isNaN(fb)) {
                return "ERROR: No se pudieron evaluar f(a) o f(b)\n" +
                        "Revisa que la ecuación sea válida y que uses 'x' como variable.\n" +
                        "Ejemplos correctos: x^2-2, cos(x)-x, e^x-3";
            }

            // Verifico que hay cambio de signo
            if (fa * fb > 0) {
                return "ERROR: No hay cambio de signo en el intervalo\n" +
                        "f(a) = " + String.format("%.4f", fa) + "\n" +
                        "f(b) = " + String.format("%.4f", fb) + "\n" +
                        "Necesitas un intervalo donde f(a) * f(b) < 0";
            }

            // Variables para el algoritmo
            int iteracion = 1; // Contador de iteraciones
            double m = 0; // Punto medio
            double mAnterior = a; // Para calcular el error
            double error = 1.0; // Error inicial
            int maxIter = 100; // Máximo número de iteraciones

            // CICLO PRINCIPAL DEL MÉTODO DE BISECCIÓN
            // Continúa mientras el error sea mayor que la tolerancia
            while (error > tol && iteracion <= maxIter) {

                // Calcular el punto medio
                m = (a + b) / 2.0;
                double fm = evalM.evaluar(m);

                // Verifico que la evaluación de f(m) sea válida
                if (Math.abs(fm) < 1e-10) {
                    resultado.append("Iteración: " + iteracion + "\n");
                    resultado.append("x_n: " + String.format("%.6f", m) + "\n");
                    resultado.append("Error relativo: " + String.format("%.8f", 0.0) + "\n");
                    return resultado.toString();
                }

                // Decidir cuál subintervalo mantener
                if (fa * fm < 0) {
                    b = m;
                    fb = fm;
                } else {
                    a = m;
                    fa = fm;
                }

                // Calcular el error relativo
                error = Math.abs(m - mAnterior) / Math.abs(m);

                // Si el error es menor que la tolerancia, terminamos
                if (error <= tol) {
                    resultado.append("Iteración: " + iteracion + "\n");
                    resultado.append("x_n: " + String.format("%.6f", m) + "\n");
                    resultado.append("Error relativo: " + String.format("%.8f", error) + "\n");
                    return resultado.toString();
                }

                // Preparo para la siguiente iteración
                mAnterior = m;
                iteracion++;
            }

            // Si se alcanzó el máximo de iteraciones
            resultado.append("Iteración: " + (iteracion - 1) + "\n");
            resultado.append("x_n: " + String.format("%.6f", m) + "\n");
            resultado.append("Error relativo: " + String.format("%.8f", error) + "\n");

            return resultado.toString();

        } catch (Exception e) {
            // Si hay un error, lo muestro
            return "ERROR AL EVALUAR LA ECUACIÓN:\n" + e.getMessage() + "\n\n" +
                    "Ejemplos de ecuaciones válidas:\n" +
                    "  • x^2 - 2\n" +
                    "  • cos(x) - x\n" +
                    "  • x^3 - 4*x + 1\n" +
                    "  • e^x - 3\n" +
                    "  • ln(x) + x - 2";
        }
    }
}
