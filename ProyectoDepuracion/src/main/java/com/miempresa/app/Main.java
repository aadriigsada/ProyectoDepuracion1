package com.miempresa.app;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();
        Utils utils = new Utils();

        // División segura
        int resultado;
        try {
            resultado = calc.dividir(10, 2);
        } catch (ArithmeticException e) {
            resultado = 0;
        }

        // Mensaje en mayúsculas
        String mensaje = "Hola Mundo";
        String mensajeMayus = utils.convertirMayusculas(mensaje);

        // Mostrar en ventana emergente
        JOptionPane.showMessageDialog(
            null,
            "Resultado: " + resultado + "\n" + mensajeMayus,
            "Mensaje",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
