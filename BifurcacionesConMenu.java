import javax.swing.*;

public class BifurcacionesConMenu {

    public static void main(String[] args) {
        boolean continuar = true;  // controla el ciclo del menú

        while (continuar) {
            // Menú con botones personalizados
            String[] opciones = {"Ingresar otro número", "Salir"};
            int eleccion = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione una opción:",
                    "Menú principal",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (eleccion == 0) {  // Ingresar otro número
                solicitarYAnalizarNumero();
            } else {  // Salir o cerrar ventana
                continuar = false;
            }
        }

        JOptionPane.showMessageDialog(null, "¡Programa finalizado!", 
                                      "Salida", JOptionPane.INFORMATION_MESSAGE);
    }

    // Método que pide un número y aplica las reglas de bifurcación
    public static void solicitarYAnalizarNumero() {
        String entradaUsuario = JOptionPane.showInputDialog(
                null,
                "Ingrese un número entero:",
                "Entrada de datos",
                JOptionPane.QUESTION_MESSAGE
        );

        if (entradaUsuario == null) { 
            // Si el usuario presiona "Cancelar"
            return;
        }

        try {
            int numeroIngresado = Integer.parseInt(entradaUsuario);
            String resultado = aplicarReglas(numeroIngresado);

            JOptionPane.showMessageDialog(
                    null,
                    resultado,
                    "Resultado del análisis",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "⚠ Error: Debe ingresar un número entero válido.",
                    "Error de entrada",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Método que aplica las reglas de bifurcación
    public static String aplicarReglas(int numero) {
        StringBuilder mensaje = new StringBuilder();

        // if
        if (numero > 0) {
            mensaje.append("✔ El número es positivo.\n");
        }

        // if-else
        if (numero % 2 == 0) {
            mensaje.append("✔ El número es par.\n");
        } else {
            mensaje.append("✔ El número es impar.\n");
        }

        // if-else-if
        if (numero < 0) {
            mensaje.append("✔ El número es negativo.\n");
        } else if (numero == 0) {
            mensaje.append("✔ El número es igual a cero.\n");
        } else {
            mensaje.append("✔ El número es mayor que cero.\n");
        }

        // switch
        switch (numero) {
            case 1:
                mensaje.append("✔ Ingresaste específicamente el número UNO.\n");
                break;
            case 2:
                mensaje.append("✔ Ingresaste específicamente el número DOS.\n");
                break;
            case 3:
                mensaje.append("✔ Ingresaste específicamente el número TRES.\n");
                break;
            default:
                mensaje.append("✔ Ingresaste un número distinto de 1, 2 o 3.\n");
                break;
        }

        return mensaje.toString();
    }
}
